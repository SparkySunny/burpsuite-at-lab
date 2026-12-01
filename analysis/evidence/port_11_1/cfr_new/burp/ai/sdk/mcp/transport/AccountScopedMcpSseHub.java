/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.burpai.spec.dto.McpEnvelope;
import burp.ai.sdk.burpai.sse.SseLineBuffer;
import burp.ai.sdk.common.transport.SseEvent;
import burp.ai.sdk.common.transport.SseEventParser;
import burp.ai.sdk.common.util.DisposableTracker;
import burp.ai.sdk.mcp.ActivationRequest;
import burp.ai.sdk.mcp.ActivationResult;
import burp.ai.sdk.mcp.ConnectionHandoverManager;
import burp.ai.sdk.mcp.ConnectionHandoverState;
import burp.ai.sdk.mcp.HandoverLifecycleEvent;
import burp.ai.sdk.mcp.HandoverTelemetrySink;
import burp.ai.sdk.mcp.network.McpNetworkProvider;
import burp.ai.sdk.mcp.network.PostResponse;
import burp.ai.sdk.mcp.network.SseConnection;
import burp.ai.sdk.mcp.transport.AccountScopedMcpStatelessTransport;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.spec.McpSchema;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.Disposable;
import reactor.core.Exceptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.retry.Retry;

public final class AccountScopedMcpSseHub
implements ConnectionHandoverManager {
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpSseHub.class);
    private static final int HTTP_CONFLICT = 409;
    private static final int HTTP_FORBIDDEN = 403;
    private static final String CONNECTION_MISMATCH_BODY = "Connection not owned by account";
    private static final Set<Integer> RETRYABLE_TRANSPORT_STATUS = Set.of(Integer.valueOf(0), Integer.valueOf(502), Integer.valueOf(503), Integer.valueOf(504));
    private static final Retry TRANSIENT_RETRY = Retry.backoff(5L, Duration.ofMillis(250L)).maxBackoff(Duration.ofSeconds(2L)).filter(AccountScopedMcpSseHub::isRetryableTransport).onRetryExhaustedThrow((spec, signal) -> signal.failure());
    private static final Retry RECONNECT_RETRY = Retry.backoff(Long.MAX_VALUE, Duration.ofMillis(500L)).maxBackoff(Duration.ofSeconds(30L)).jitter(0.5).transientErrors(true);
    private static final Duration DEFAULT_IDLE_TIMEOUT = Duration.ofSeconds(90L);
    private final McpNetworkProvider networkProvider;
    private final McpJsonMapper jsonMapper;
    private final String sseUrl;
    private final String postUrl;
    private final String claimUrlTemplate;
    private final Supplier<Map<String, String>> headerSupplier;
    private final Supplier<@Nullable String> engagementIdSupplier;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final AtomicReference<ConnectionHandoverState> handoverState = new AtomicReference<ConnectionHandoverState.Connecting>(new ConnectionHandoverState.Connecting(null));
    private final Sinks.Many<HandoverLifecycleEvent> telemetryEvents = Sinks.many().multicast().directBestEffort();
    private final HandoverTelemetrySink.Delivery telemetryDelivery;
    private final Disposable telemetrySubscription;
    private final AtomicBoolean handoverNegotiated = new AtomicBoolean(false);
    private final Sinks.Empty<Void> closeSignal = Sinks.empty();
    private final AtomicReference<@Nullable Mono<ActivationResult>> rotationInFlight = new AtomicReference();
    private final AtomicReference<@Nullable SseConnection> candidateConnectionRef = new AtomicReference();
    private final ConcurrentHashMap<String, SseConnection> drainingConnections = new ConcurrentHashMap();
    private final AtomicReference<@Nullable SseConnection> sseConnectionRef = new AtomicReference();
    private final AtomicReference<@Nullable String> mcpConnectionId = new AtomicReference();
    private final AtomicReference<@Nullable Sinks.One<String>> connectionAcceptedSink = new AtomicReference();
    private volatile @Nullable MessageHandler messageHandler;
    private final Set<String> claimedSessions = ConcurrentHashMap.newKeySet();
    private final Set<String> supersededConnectionIds = ConcurrentHashMap.newKeySet();
    private final Retry transientRetry;
    private final Retry reconnectRetry;
    private final Duration idleTimeout;
    private final Duration candidatePreparationTimeout;
    private final Scheduler reconnectScheduler;
    private final boolean ownsScheduler;
    private final DisposableTracker disposables = new DisposableTracker();
    private final AtomicLong lastInboundMillis = new AtomicLong(0L);
    private final AtomicBoolean reconnectLoopRunning = new AtomicBoolean(false);
    private final AtomicReference<@Nullable Sinks.Empty<Void>> currentLifetime = new AtomicReference();
    private final AtomicLong connectionGeneration = new AtomicLong(0L);

    static boolean isRetryableTransport(Throwable t) {
        return t instanceof RetryableTransportException;
    }

    private AccountScopedMcpSseHub(McpNetworkProvider networkProvider, McpJsonMapper jsonMapper, String sseUrl, String postUrl, String claimUrlTemplate, Supplier<Map<String, String>> headerSupplier, Supplier<@Nullable String> engagementIdSupplier, Retry transientRetry, Retry reconnectRetry, Duration idleTimeout, Duration candidatePreparationTimeout, Scheduler reconnectScheduler, boolean ownsScheduler, HandoverTelemetrySink telemetrySink) {
        this.networkProvider = networkProvider;
        this.jsonMapper = jsonMapper;
        this.sseUrl = sseUrl;
        this.postUrl = postUrl;
        this.claimUrlTemplate = claimUrlTemplate;
        this.headerSupplier = headerSupplier;
        this.engagementIdSupplier = engagementIdSupplier;
        this.transientRetry = transientRetry;
        this.reconnectRetry = reconnectRetry;
        this.idleTimeout = idleTimeout;
        this.candidatePreparationTimeout = candidatePreparationTimeout;
        this.reconnectScheduler = reconnectScheduler;
        this.ownsScheduler = ownsScheduler;
        this.telemetryDelivery = HandoverTelemetrySink.async(telemetrySink, failure -> log.warn("Handover telemetry delivery failed", (Throwable)failure));
        this.telemetrySubscription = this.telemetryEvents.asFlux().subscribe(this.telemetryDelivery::accept);
    }

    public Mono<String> connect() {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        Sinks.One<String> existing = this.connectionAcceptedSink.get();
        if (existing != null) {
            return existing.asMono();
        }
        Sinks.One sink = Sinks.one();
        if (!this.connectionAcceptedSink.compareAndSet(null, sink)) {
            Sinks.One<String> winner = this.connectionAcceptedSink.get();
            return winner == null ? Mono.error(new IllegalStateException("connect race")) : winner.asMono();
        }
        Supplier<Map<String, String>> connectHeaders = () -> {
            HashMap<String, String> headers = new HashMap<String, String>(this.headerSupplier.get());
            headers.put("Accept", "text/event-stream");
            headers.put("X-MCP-Capabilities", this.transportCapabilities());
            headers.put("X-MCP-Connection-Mode", "active");
            String engagementId = this.engagementIdSupplier.get();
            if (engagementId != null && !engagementId.isBlank()) {
                headers.put("Burpai-Engagement-Id", engagementId);
            }
            return headers;
        };
        this.startReconnectLoop(connectHeaders);
        return sink.asMono();
    }

    private void startReconnectLoop(Supplier<Map<String, String>> connectHeaders) {
        if (!this.reconnectLoopRunning.compareAndSet(false, true)) {
            return;
        }
        Mono<Void> loop = Mono.defer(() -> this.openOneConnection(connectHeaders)).retryWhen(this.reconnectRetry).repeat(() -> !this.closed.get()).then();
        Disposable loopSubscription = loop.subscribe(unused -> {}, err -> log.error("Account-scoped MCP SSE reconnect loop terminated", (Throwable)err));
        this.disposables.track(loopSubscription);
    }

    private Mono<Void> openOneConnection(Supplier<Map<String, String>> connectHeaders) {
        if (this.closed.get()) {
            return Mono.empty();
        }
        SseEventParser parser = new SseEventParser(this::handleSseEvent);
        SseLineBuffer lineBuffer = new SseLineBuffer(parser::processLine, this.networkProvider.sseDeliveryMode());
        Sinks.Empty lifetime = Sinks.empty();
        Consumer<String> activityTrackingChunkHandler = chunk -> {
            this.markInbound();
            lineBuffer.accept((String)chunk);
        };
        return this.networkProvider.openSseStream(this.sseUrl, connectHeaders, activityTrackingChunkHandler).flatMap(connection -> this.onSseEstablished((SseConnection)connection, lifetime)).then(lifetime.asMono());
    }

    private Mono<Void> onSseEstablished(SseConnection connection, Sinks.Empty<Void> lifetime) {
        if (this.closed.get()) {
            return this.closeQuietly(connection, "close-after-close");
        }
        SseConnection previous = this.sseConnectionRef.getAndSet(connection);
        if (previous != null) {
            this.closeQuietly(previous, "close-previous").subscribe();
        }
        if (this.closed.get()) {
            this.sseConnectionRef.compareAndSet(connection, null);
            return this.closeQuietly(connection, "close-after-close");
        }
        long generation = this.connectionGeneration.incrementAndGet();
        this.currentLifetime.set(lifetime);
        this.markInbound();
        this.armTerminationCompletion(connection, lifetime, generation);
        this.armIdleWatchdog(connection, lifetime, generation);
        log.info("Account-scoped MCP SSE connected to {} (generation {})", (Object)this.sseUrl, (Object)generation);
        return Mono.empty();
    }

    private void armTerminationCompletion(SseConnection connection, Sinks.Empty<Void> lifetime, long generation) {
        AtomicReference<@Nullable Disposable> handle = new AtomicReference<Disposable>();
        Disposable completion = connection.completion().onErrorReturn(SseConnection.TerminationReason.READ_ERROR).doFinally(signal -> {
            Disposable self = (Disposable)handle.get();
            if (self != null) {
                this.disposables.untrack(self);
            }
        }).subscribe(reason -> {
            if (this.closed.get() || this.connectionGeneration.get() != generation || reason == SseConnection.TerminationReason.LOCAL_CLOSE) {
                return;
            }
            String previous = this.mcpConnectionId.get();
            if (reason == SseConnection.TerminationReason.REPLACED) {
                HashMap<String, Object> terminal = new HashMap<String, Object>();
                terminal.put("type", "connection.closed");
                terminal.put("reason", "replaced");
                if (previous != null) {
                    terminal.put("mcp_connection_id", previous);
                }
                this.handleConnectionClosed(terminal);
                return;
            }
            this.handoverState.set(new ConnectionHandoverState.Connecting(previous));
            this.notifyConnectionDraining(previous);
            if (this.handoverNegotiated.get()) {
                Mono.defer(this::rotate).retryWhen(Retry.backoff(2L, Duration.ofMillis(100L)).maxBackoff(Duration.ofMillis(500L)).filter(error -> {
                    if (!(error instanceof CandidateTerminatedException)) return false;
                    CandidateTerminatedException terminated = (CandidateTerminatedException)error;
                    if (terminated.reason == SseConnection.TerminationReason.EOF) return true;
                    if (terminated.reason != SseConnection.TerminationReason.READ_ERROR) return false;
                    return true;
                })).subscribe(ignored -> {}, error -> {
                    if (!this.closed.get() && this.connectionGeneration.get() == generation) {
                        this.emitTelemetry(new HandoverLifecycleEvent(HandoverLifecycleEvent.Phase.FALLBACK, HandoverLifecycleEvent.Outcome.FAILED, reason == SseConnection.TerminationReason.APPLICATION_UNRESPONSIVE ? HandoverLifecycleEvent.Reason.APPLICATION_UNRESPONSIVE : HandoverLifecycleEvent.Reason.CLIENT_DISCONNECTED, Duration.ZERO, null));
                        lifetime.tryEmitError(new RecycleForBackoff("handover recovery failed: " + error.getMessage()));
                    }
                });
                return;
            }
            this.sseConnectionRef.compareAndSet(connection, null);
            lifetime.tryEmitEmpty();
        }, error -> {
            if (!this.closed.get() && this.connectionGeneration.get() == generation) {
                this.notifyConnectionDraining(this.mcpConnectionId.get());
                this.sseConnectionRef.compareAndSet(connection, null);
                lifetime.tryEmitEmpty();
            }
        });
        handle.set(completion);
        this.disposables.track(completion);
    }

    private void recycleForBackoffReconnect(long generation, String reason) {
        Sinks.Empty<Void> lifetime;
        if (this.closed.get() || this.connectionGeneration.get() != generation) {
            log.debug("Skipping stale/closed recycle (captured generation {}, current {}): {}", generation, this.connectionGeneration.get(), reason);
            return;
        }
        this.notifyConnectionDraining(this.mcpConnectionId.get());
        SseConnection connection = this.sseConnectionRef.getAndSet(null);
        log.warn("Recycling account-scoped MCP SSE connection for backoff reconnect: {}", (Object)reason);
        if (connection != null) {
            this.closeQuietly(connection, "close-recycle").subscribe();
        }
        if ((lifetime = this.currentLifetime.get()) != null) {
            lifetime.tryEmitError(new RecycleForBackoff(reason));
        }
    }

    private void armIdleWatchdog(SseConnection connection, Sinks.Empty<Void> lifetime, long generation) {
        long idleMillis = this.idleTimeout.toMillis();
        Duration pollInterval = Duration.ofMillis(Math.max(1L, idleMillis / 4L));
        AtomicReference<@Nullable Disposable> handle = new AtomicReference<Disposable>();
        Disposable watchdog = Flux.interval(pollInterval, pollInterval, this.reconnectScheduler).takeUntil(tick -> this.closed.get() || this.connectionGeneration.get() != generation).filter(tick -> this.nowMillis() - this.lastInboundMillis.get() >= idleMillis).next().doFinally(signal -> {
            Disposable self = (Disposable)handle.get();
            if (self != null) {
                this.disposables.untrack(self);
            }
        }).doOnNext(tick -> {
            if (this.closed.get() || this.connectionGeneration.get() != generation) {
                return;
            }
            log.warn("Account-scoped MCP SSE idle for >{} with no inbound frame; recycling connection to {}", (Object)this.idleTimeout, (Object)this.sseUrl);
            this.sseConnectionRef.compareAndSet(connection, null);
            this.closeQuietly(connection, "close-idle").subscribe();
            lifetime.tryEmitEmpty();
        }).subscribe(unused -> {}, err -> log.warn("idle-watchdog error", (Throwable)err));
        handle.set(watchdog);
        this.disposables.track(watchdog);
    }

    private void markInbound() {
        this.lastInboundMillis.set(this.nowMillis());
    }

    private long nowMillis() {
        return this.reconnectScheduler.now(TimeUnit.MILLISECONDS);
    }

    private Mono<Void> closeQuietly(SseConnection connection, String context) {
        return connection.close().doOnError(ex -> log.warn(context, (Throwable)ex)).onErrorResume(ex -> Mono.empty());
    }

    public @Nullable String mcpConnectionId() {
        return this.mcpConnectionId.get();
    }

    @Override
    public ConnectionHandoverState state() {
        return this.handoverState.get();
    }

    @Override
    public Flux<ConnectionHandoverManager.HandoverLifecycleEvent> events() {
        return this.telemetry().map(AccountScopedMcpSseHub::toCompatibilityEvent);
    }

    @Override
    public Flux<HandoverLifecycleEvent> telemetry() {
        return this.telemetryEvents.asFlux();
    }

    public long telemetryDeliveryFailures() {
        return this.telemetryDelivery.failureCount();
    }

    private static ConnectionHandoverManager.HandoverLifecycleEvent toCompatibilityEvent(HandoverLifecycleEvent event) {
        String correlationId = event.correlationId();
        return new ConnectionHandoverManager.HandoverLifecycleEvent(ConnectionHandoverManager.HandoverLifecycleEvent.Event.valueOf(event.phase().name()), ConnectionHandoverManager.HandoverLifecycleEvent.Outcome.valueOf(event.outcome().name()), ConnectionHandoverManager.HandoverLifecycleEvent.Reason.valueOf(event.reason().name()), event.elapsed(), correlationId == null ? null : UUID.fromString(correlationId));
    }

    private synchronized void emitTelemetry(HandoverLifecycleEvent event) {
        Sinks.EmitResult result = this.telemetryEvents.tryEmitNext(event);
        if (result.isFailure() && result != Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER) {
            log.warn("Handover telemetry stream rejected event: {}", (Object)result);
        }
    }

    private void emitTelemetry(HandoverLifecycleEvent.Phase phase, HandoverLifecycleEvent.Outcome outcome, HandoverLifecycleEvent.Reason reason, long startedNanos, @Nullable String correlationId) {
        this.emitTelemetry(new HandoverLifecycleEvent(phase, outcome, reason, Duration.ofNanos(Math.max(0L, System.nanoTime() - startedNanos)), correlationId));
    }

    @Override
    public synchronized Mono<ActivationResult> rotate() {
        if (!this.handoverNegotiated.get()) {
            return Mono.error(new UnsupportedOperationException("Connection handover is unsupported"));
        }
        Mono<ActivationResult> existing = this.rotationInFlight.get();
        if (existing != null) {
            return existing;
        }
        Mono<ActivationResult> created = Mono.defer(this::performRotation).doFinally(signal -> this.rotationInFlight.set(null)).cache();
        this.rotationInFlight.set(created);
        return created;
    }

    private Mono<ActivationResult> performRotation() {
        String activeConnectionId = this.mcpConnectionId.get();
        if (activeConnectionId == null) {
            return Mono.error(new IllegalStateException("connection.accepted has not arrived yet"));
        }
        UUID activationId = UUID.randomUUID();
        long startedNanos = System.nanoTime();
        String correlationId = activationId.toString();
        CandidateSlot slot = new CandidateSlot(activeConnectionId);
        SseEventParser parser = new SseEventParser(slot::handleEvent);
        SseLineBuffer lines = new SseLineBuffer(parser::processLine, this.networkProvider.sseDeliveryMode());
        Supplier<Map<String, String>> headers = () -> {
            HashMap<String, String> result = new HashMap<String, String>(this.headerSupplier.get());
            result.put("Accept", "text/event-stream");
            result.put("X-MCP-Capabilities", this.transportCapabilities());
            result.put("X-MCP-Connection-Mode", "candidate");
            String engagementId = this.engagementIdSupplier.get();
            if (engagementId != null && !engagementId.isBlank()) {
                result.put("Burpai-Engagement-Id", engagementId);
            }
            return result;
        };
        return this.networkProvider.openCandidateSseStream(this.sseUrl, headers, lines::accept).flatMap(candidate -> {
            this.candidateConnectionRef.set((SseConnection)candidate);
            Mono preparation = slot.accepted.asMono().flatMap(candidateId -> {
                this.handoverState.set(new ConnectionHandoverState.Preparing(activeConnectionId, (String)candidateId));
                this.emitTelemetry(HandoverLifecycleEvent.Phase.CANDIDATE, HandoverLifecycleEvent.Outcome.ACCEPTED, HandoverLifecycleEvent.Reason.NEGOTIATED, startedNanos, correlationId);
                LinkedHashSet<String> snapshot = new LinkedHashSet<String>(new TreeSet<String>(this.claimedSessions));
                return this.sendReadiness((String)candidateId, (Set<String>)snapshot).doOnSuccess(ignored -> this.emitTelemetry(HandoverLifecycleEvent.Phase.CANDIDATE, HandoverLifecycleEvent.Outcome.READY, HandoverLifecycleEvent.Reason.READY, startedNanos, correlationId)).then(Mono.defer(() -> {
                    slot.beginPromotion();
                    return this.sendActivation((String)candidateId, new ActivationRequest(activationId, activeConnectionId, snapshot));
                }));
            });
            Mono candidateFrameFailure = slot.preparationFailure.asMono().then(Mono.never());
            Mono terminated = candidate.completion().flatMap(reason -> reason == SseConnection.TerminationReason.LOCAL_CLOSE ? Mono.never() : Mono.error(new CandidateTerminatedException((SseConnection.TerminationReason)((Object)((Object)reason))))).switchIfEmpty(Mono.never());
            return Mono.firstWithSignal(preparation, terminated, candidateFrameFailure).timeout(this.candidatePreparationTimeout);
        }).doOnNext(result -> {
            SseConnection candidate = this.candidateConnectionRef.getAndSet(null);
            if (candidate == null) {
                throw new IllegalStateException("candidate connection disappeared");
            }
            SseConnection old = this.sseConnectionRef.getAndSet(candidate);
            String drainingConnectionId = result.drainingConnectionId();
            if (old != null && drainingConnectionId != null) {
                SseConnection displaced = this.drainingConnections.put(drainingConnectionId, old);
                if (displaced != null && displaced != old) {
                    this.closeQuietly(displaced, "close-displaced-draining").subscribe();
                }
            } else if (old != null) {
                this.closeQuietly(old, "close-undrained-old-active").subscribe();
            }
            this.supersededConnectionIds.add(activeConnectionId);
            if (result.drainingConnectionId() != null) {
                this.notifyConnectionDraining(activeConnectionId);
            }
            this.mcpConnectionId.set(result.activeConnectionId());
            if (result.drainingConnectionId() == null && this.messageHandler != null) {
                this.messageHandler.onConnectionReset(result.activeConnectionId());
            }
            long generation = this.connectionGeneration.incrementAndGet();
            this.handoverState.set((ConnectionHandoverState)((Object)(result.drainingConnectionId() == null ? new ConnectionHandoverState.Active(result.activeConnectionId()) : new ConnectionHandoverState.Draining(result.activeConnectionId(), result.drainingConnectionId()))));
            this.emitTelemetry(HandoverLifecycleEvent.Phase.ACTIVATION, result.outcome() == ActivationResult.Outcome.ACTIVATED ? HandoverLifecycleEvent.Outcome.ACTIVATED : HandoverLifecycleEvent.Outcome.ALREADY_ACTIVATED, HandoverLifecycleEvent.Reason.READY, startedNanos, correlationId);
            Sinks.Empty<Void> lifetime = this.currentLifetime.get();
            if (lifetime != null) {
                this.armTerminationCompletion(candidate, lifetime, generation);
                this.armIdleWatchdog(candidate, lifetime, generation);
            }
            slot.completePromotion();
        }).takeUntilOther(this.closeSignal.asMono()).onErrorResume(error -> {
            slot.abortPromotion();
            Throwable unwrapped = Exceptions.unwrap(error);
            this.emitTelemetry(HandoverLifecycleEvent.Phase.CANDIDATE, unwrapped instanceof TimeoutException ? HandoverLifecycleEvent.Outcome.TIMEOUT : HandoverLifecycleEvent.Outcome.FAILED, unwrapped instanceof TimeoutException ? HandoverLifecycleEvent.Reason.APPLICATION_UNRESPONSIVE : HandoverLifecycleEvent.Reason.UNKNOWN, startedNanos, correlationId);
            return this.closeCandidateAwaited().then(Mono.error(error));
        });
    }

    private void handleCandidateSseEvent(SseEvent event, CandidateSlot slot) {
        if (!"message".equals(event.event() == null ? "message" : event.event()) || event.data().isBlank()) {
            return;
        }
        try {
            Map envelope = this.jsonMapper.readValue(event.data(), Map.class);
            Object type = envelope.get("type");
            if ("connection.accepted".equals(type)) {
                String candidateId = AccountScopedMcpSseHub.connectionIdFrom(envelope);
                if (candidateId == null || !"candidate".equals(envelope.get("connection_mode")) || !slot.expectedActiveConnectionId.equals(envelope.get("active_connection_id"))) {
                    slot.failPreparation(new IllegalStateException("Invalid candidate acceptance"));
                    return;
                }
                slot.connectionId.set(candidateId);
                slot.accepted.tryEmitValue(candidateId);
            } else if ("mcp.message".equals(type)) {
                String candidateId = slot.connectionId.get();
                if (candidateId == null || !candidateId.equals(AccountScopedMcpSseHub.connectionIdFrom(envelope))) {
                    slot.failPreparation(new IllegalStateException("Candidate message generation mismatch"));
                    return;
                }
                this.handleMcpMessage(envelope, false, candidateId);
            } else if ("connection.closed".equals(type)) {
                slot.failPreparation(new IllegalStateException("Candidate closed before activation"));
            }
        }
        catch (Exception error) {
            slot.failPreparation(new IllegalStateException("Invalid candidate event", error));
        }
    }

    Mono<Void> prepareRequestSession(String connectionId, String sessionId, String method) {
        ConnectionHandoverState.Verifying verifying;
        ConnectionHandoverState.Preparing preparing;
        boolean candidate;
        ConnectionHandoverState state = this.handoverState.get();
        boolean bl = candidate = state instanceof ConnectionHandoverState.Preparing && connectionId.equals((preparing = (ConnectionHandoverState.Preparing)state).candidateConnectionId()) || state instanceof ConnectionHandoverState.Verifying && connectionId.equals((verifying = (ConnectionHandoverState.Verifying)state).connectionId());
        if (!candidate) {
            return this.claimSessionOn(connectionId, sessionId);
        }
        if ("tools/list".equals(method) && this.claimedSessions.contains(sessionId)) {
            return Mono.empty();
        }
        return Mono.error(new IllegalStateException("Candidate may only probe an already claimed session"));
    }

    Mono<Void> claimSessionOn(String connectionId, String sessionId) {
        return this.claimSessionOnceOn(connectionId, sessionId).retryWhen(this.transientRetry).doOnSuccess(ignored -> this.claimedSessions.add(sessionId));
    }

    private Mono<Void> claimSessionOnceOn(String connectionId, String sessionId) {
        String url = this.claimUrlTemplate.replace("{burpai_session_id}", sessionId);
        return Mono.defer(() -> {
            if (this.closed.get()) {
                return Mono.error(new IllegalStateException("Hub is closed"));
            }
            HashMap<String, String> headers = new HashMap<String, String>(this.headerSupplier.get());
            headers.put("Content-Type", "application/json");
            headers.put("X-MCP-Connection-Id", connectionId);
            return Mono.defer(() -> this.networkProvider.sendPost(url, "", headers)).onErrorMap(err -> new RetryableTransportException("Session claim transport error: " + err.getMessage(), (Throwable)err));
        }).flatMap(resp -> {
            int status = resp.statusCode();
            if (RETRYABLE_TRANSPORT_STATUS.contains(status)) {
                return Mono.error(new RetryableTransportException("Session claim failed: HTTP " + status));
            }
            if (AccountScopedMcpSseHub.isConnectionMismatch(resp)) {
                return this.recycleForConnectionMismatch(connectionId, "Session claim for " + sessionId);
            }
            if (status >= 400) {
                return Mono.error(new RuntimeException("Session claim failed: HTTP " + status));
            }
            return Mono.empty();
        });
    }

    private Mono<Void> sendReadiness(String candidateId, Set<String> sessions) {
        this.handoverState.set(new ConnectionHandoverState.Verifying(candidateId));
        return this.jsonBody(Map.of("mcp_session_ids", sessions)).flatMap(body -> this.networkProvider.sendHandoverReadiness(this.connectionControlUrl(candidateId, "readiness"), (String)body, this.controlHeaders(candidateId))).flatMap(response -> response.statusCode() >= 400 ? Mono.error(new IllegalStateException("Candidate readiness failed: HTTP " + response.statusCode())) : Mono.empty());
    }

    private Mono<ActivationResult> sendActivation(String candidateId, ActivationRequest request) {
        return this.jsonBody(request).flatMap(body -> this.networkProvider.sendHandoverActivation(this.connectionControlUrl(candidateId, "activate"), (String)body, this.controlHeaders(candidateId))).flatMap(response -> {
            if (response.statusCode() >= 400) {
                return Mono.error(new ActivationRejected(response.statusCode()));
            }
            String body = response.body();
            if (body == null || body.isBlank()) {
                return Mono.error(new IllegalStateException("Empty activation result"));
            }
            return Mono.fromCallable(() -> this.jsonMapper.readValue(body, ActivationResult.class)).map(result -> AccountScopedMcpSseHub.validateActivationResult(candidateId, request, result));
        }).retryWhen(Retry.max(1L).filter(error -> !(error instanceof ActivationRejected) && !(error instanceof ActivationResultMismatch)));
    }

    private static ActivationResult validateActivationResult(String candidateId, ActivationRequest request, ActivationResult result) {
        boolean completedReplay;
        if (!request.activationId().equals(result.activationId())) {
            throw new ActivationResultMismatch("activation_id");
        }
        if (!candidateId.equals(result.activeConnectionId())) {
            throw new ActivationResultMismatch("active_connection_id");
        }
        boolean expectedDraining = Objects.equals(request.expectedActiveConnectionId(), result.drainingConnectionId());
        boolean bl = completedReplay = result.outcome() == ActivationResult.Outcome.ALREADY_ACTIVATED && result.drainingConnectionId() == null;
        if (!expectedDraining && !completedReplay) {
            throw new ActivationResultMismatch("draining_connection_id");
        }
        return result;
    }

    private Mono<String> jsonBody(Object value) {
        return Mono.fromCallable(() -> this.jsonMapper.writeValueAsString(value));
    }

    private Map<String, String> controlHeaders(String candidateId) {
        HashMap<String, String> headers = new HashMap<String, String>(this.headerSupplier.get());
        headers.put("Content-Type", "application/json");
        headers.put("X-MCP-Connection-Id", candidateId);
        return headers;
    }

    private String connectionControlUrl(String connectionId, String operation) {
        String base = this.sseUrl.endsWith("/") ? this.sseUrl.substring(0, this.sseUrl.length() - 1) : this.sseUrl;
        return base + "/connections/" + connectionId + "/" + operation;
    }

    private Mono<Void> closeCandidateAwaited() {
        SseConnection candidate = this.candidateConnectionRef.getAndSet(null);
        String active = this.mcpConnectionId.get();
        if (active != null && !this.closed.get()) {
            this.handoverState.set(new ConnectionHandoverState.Active(active));
        }
        return candidate == null ? Mono.empty() : this.closeQuietly(candidate, "close-candidate");
    }

    @Override
    public void close() {
        this.closeGracefully().block();
    }

    private String transportCapabilities() {
        return this.messageHandler instanceof AccountScopedMcpStatelessTransport ? "connection-handover-v1,mcp-2026-07-28" : "connection-handover-v1";
    }

    public void setMessageHandler(@Nullable MessageHandler handler) {
        this.messageHandler = handler;
    }

    public Mono<Void> sendForSession(String mcpSessionId, McpSchema.JSONRPCMessage message) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        String connectionId = this.mcpConnectionId.get();
        if (connectionId == null) {
            return Mono.error(new IllegalStateException("connection.accepted has not arrived yet"));
        }
        return this.sendForSessionOnConnection(connectionId, mcpSessionId, message);
    }

    Mono<Void> sendForSessionOnConnection(String connectionId, String mcpSessionId, McpSchema.JSONRPCMessage message) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        return this.sendForSessionWithConflictRetry(connectionId, mcpSessionId, message).retryWhen(this.transientRetry);
    }

    Mono<Void> sendPinnedForSession(String connectionId, String sessionId, McpSchema.JSONRPCMessage response) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        return this.postForSession(connectionId, sessionId, response).flatMap(AccountScopedMcpSseHub::completeOrPostError).retryWhen(this.transientRetry);
    }

    private void notifyConnectionDraining(@Nullable String connectionId) {
        MessageHandler handler = this.messageHandler;
        if (connectionId != null && this.handoverNegotiated.get() && handler != null) {
            handler.onConnectionDraining(connectionId);
        }
    }

    private Mono<Void> sendForSessionWithConflictRetry(String connectionId, String mcpSessionId, McpSchema.JSONRPCMessage message) {
        return this.postForSession(connectionId, mcpSessionId, message).flatMap(resp -> {
            if (resp.statusCode() == 409) {
                log.info("MCP POST 409 for session {}; re-claiming and retrying", (Object)mcpSessionId);
                return this.claimSessionOnceOn(connectionId, mcpSessionId).then(this.postForSession(connectionId, mcpSessionId, message)).flatMap(AccountScopedMcpSseHub::completeOrPostError);
            }
            return AccountScopedMcpSseHub.completeOrPostError(resp);
        });
    }

    private Mono<PostResponse> postForSession(String connectionId, String mcpSessionId, McpSchema.JSONRPCMessage message) {
        return Mono.fromCallable(() -> {
            String inner = this.jsonMapper.writeValueAsString(message);
            McpEnvelope.AccountScoped.RawMcpMessage envelope = new McpEnvelope.AccountScoped.RawMcpMessage("mcp.message", connectionId, mcpSessionId, inner);
            String body = this.jsonMapper.writeValueAsString(envelope);
            HashMap<String, String> headers = new HashMap<String, String>(this.headerSupplier.get());
            headers.put("Content-Type", "application/json");
            headers.put("MCP-Session-Id", mcpSessionId);
            headers.put("X-MCP-Connection-Id", connectionId);
            return new PreparedPost(body, headers);
        }).flatMap(prepared -> this.networkProvider.sendPost(this.postUrl, prepared.body, prepared.headers).onErrorMap(err -> new RetryableTransportException("MCP POST transport error: " + err.getMessage(), (Throwable)err))).flatMap(resp -> AccountScopedMcpSseHub.isConnectionMismatch(resp) ? this.recycleForConnectionMismatch(connectionId, "MCP POST") : Mono.just(resp));
    }

    private static Mono<Void> completeOrPostError(PostResponse resp) {
        int status = resp.statusCode();
        if (RETRYABLE_TRANSPORT_STATUS.contains(status)) {
            return Mono.error(new RetryableTransportException("MCP POST failed: HTTP " + status));
        }
        if (status >= 400) {
            return Mono.error(new RuntimeException("MCP POST failed: HTTP " + status));
        }
        return Mono.empty();
    }

    private static boolean isConnectionMismatch(PostResponse resp) {
        String body = resp.body();
        return resp.statusCode() == 403 && body != null && body.contains(CONNECTION_MISMATCH_BODY);
    }

    private <T> Mono<T> recycleForConnectionMismatch(String requestConnectionId, String context) {
        if (!requestConnectionId.equals(this.mcpConnectionId.get())) {
            return Mono.error(new RuntimeException(context + " failed: HTTP 403 connection_account_mismatch for superseded mcp_connection_id=" + requestConnectionId + " (already re-synced; connection kept)"));
        }
        this.recycleForBackoffReconnect(this.connectionGeneration.get(), context + " rejected with connection_account_mismatch for mcp_connection_id=" + requestConnectionId);
        return Mono.error(new RuntimeException(context + " failed: HTTP 403 connection_account_mismatch (mcp_connection_id=" + requestConnectionId + " is dead; connection recycled)"));
    }

    public Mono<Void> claimSession(String burpaiSessionId) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        String connectionId = this.mcpConnectionId.get();
        if (connectionId == null) {
            return Mono.error(new IllegalStateException("connection.accepted has not arrived yet"));
        }
        return this.claimSessionOn(connectionId, burpaiSessionId);
    }

    public Mono<Void> closeGracefully() {
        this.closed.set(true);
        this.closeSignal.tryEmitEmpty();
        this.handoverState.set(new ConnectionHandoverState.Closed());
        SseConnection connection = this.clearTerminalState("Hub closed before connection.accepted");
        SseConnection candidate = this.candidateConnectionRef.getAndSet(null);
        ArrayList<SseConnection> draining = new ArrayList<SseConnection>(this.drainingConnections.values());
        this.drainingConnections.clear();
        return AccountScopedMcpSseHub.closeIfPresent(connection).then(AccountScopedMcpSseHub.closeIfPresent(candidate)).thenMany(Flux.fromIterable(draining).concatMap(SseConnection::close)).then();
    }

    private static Mono<Void> closeIfPresent(@Nullable SseConnection connection) {
        return connection == null ? Mono.empty() : connection.close();
    }

    private @Nullable SseConnection clearTerminalState(String pendingConnectError) {
        this.disposables.close();
        if (this.ownsScheduler) {
            this.reconnectScheduler.dispose();
        }
        this.telemetryEvents.tryEmitComplete();
        this.telemetrySubscription.dispose();
        this.telemetryDelivery.close();
        this.messageHandler = null;
        this.claimedSessions.clear();
        this.supersededConnectionIds.clear();
        Sinks.One pending = this.connectionAcceptedSink.getAndSet(null);
        if (pending != null) {
            pending.tryEmitError(new IllegalStateException(pendingConnectError));
        }
        return this.sseConnectionRef.getAndSet(null);
    }

    private void handleSseEvent(SseEvent event) {
        this.handleSseEvent(event, null);
    }

    private void handleSseEvent(SseEvent event, @Nullable String sourceConnectionId) {
        String eventType;
        if (this.closed.get()) {
            return;
        }
        this.markInbound();
        String string = eventType = event.event() != null ? event.event() : "message";
        if (!"message".equals(eventType)) {
            log.debug("Ignoring non-message SSE event: type={}", (Object)eventType);
            return;
        }
        String data = event.data();
        if (data.isBlank()) {
            return;
        }
        try {
            Map outer = this.jsonMapper.readValue(data, Map.class);
            Object type = outer.get("type");
            if ("connection.accepted".equals(type)) {
                this.handleConnectionAccepted(outer);
                return;
            }
            if ("connection.closed".equals(type)) {
                this.handleConnectionClosed(outer, sourceConnectionId);
                return;
            }
            if ("mcp.message".equals(type)) {
                this.handleMcpMessage(outer, true, sourceConnectionId);
                return;
            }
            log.warn("Unknown SSE envelope type: {}", type);
        }
        catch (Exception e) {
            log.error("Failed to process SSE event: {}", (Object)e.getMessage(), (Object)e);
        }
    }

    private static @Nullable String connectionIdFrom(Map<String, Object> envelope) {
        String s;
        Object connectionIdObj = envelope.get("mcp_connection_id");
        return connectionIdObj instanceof String && !(s = (String)connectionIdObj).isBlank() ? s : null;
    }

    private void handleConnectionAccepted(Map<String, Object> envelope) {
        boolean reconnect;
        String connectionId = AccountScopedMcpSseHub.connectionIdFrom(envelope);
        if (connectionId == null) {
            log.warn("connection.accepted missing mcp_connection_id");
            return;
        }
        if (this.supersededConnectionIds.contains(connectionId)) {
            log.warn("Ignoring stale connection.accepted for superseded mcp_connection_id={} (current={})", (Object)connectionId, (Object)this.mcpConnectionId.get());
            return;
        }
        String previousConnectionId = this.mcpConnectionId.get();
        boolean bl = reconnect = previousConnectionId != null && !previousConnectionId.equals(connectionId);
        if (reconnect) {
            this.notifyConnectionDraining(previousConnectionId);
            this.supersededConnectionIds.add(previousConnectionId);
        }
        this.mcpConnectionId.set(connectionId);
        Object capabilities = envelope.get("negotiated_capabilities");
        boolean negotiated = AccountScopedMcpSseHub.hasHandoverCapability(capabilities);
        this.handoverNegotiated.set(negotiated);
        this.handoverState.set((ConnectionHandoverState)((Object)(negotiated ? new ConnectionHandoverState.Active(connectionId) : new ConnectionHandoverState.LegacyConnected(connectionId))));
        Sinks.One<String> sink = this.connectionAcceptedSink.get();
        if (sink != null) {
            sink.tryEmitValue(connectionId);
        }
        log.info("Received connection.accepted mcp_connection_id={}", (Object)connectionId);
        if (reconnect) {
            this.reclaimSessions(connectionId);
            MessageHandler handler = this.messageHandler;
            if (handler != null) {
                handler.onConnectionReset(connectionId);
            }
        }
    }

    private static boolean hasHandoverCapability(@Nullable Object capabilities) {
        if (!(capabilities instanceof Iterable)) {
            return false;
        }
        Iterable values2 = (Iterable)capabilities;
        for (Object value : values2) {
            if (!"connection-handover-v1".equals(value)) continue;
            return true;
        }
        return false;
    }

    private void resyncConnectionIdFromEnvelope(Map<String, Object> envelope) {
        String frameConnectionId = AccountScopedMcpSseHub.connectionIdFrom(envelope);
        if (frameConnectionId == null || this.supersededConnectionIds.contains(frameConnectionId)) {
            return;
        }
        String current = this.mcpConnectionId.get();
        if (frameConnectionId.equals(current)) {
            return;
        }
        if (current != null) {
            this.notifyConnectionDraining(current);
            this.supersededConnectionIds.add(current);
        }
        if (!this.mcpConnectionId.compareAndSet(current, frameConnectionId)) {
            return;
        }
        log.warn("Inbound mcp.message names mcp_connection_id={} but current is {}; adopting it \u2014 the connection.accepted for it was lost \u2014 and re-claiming sessions (BAE-2037)", (Object)frameConnectionId, (Object)current);
        Sinks.One<String> sink = this.connectionAcceptedSink.get();
        if (sink != null) {
            sink.tryEmitValue(frameConnectionId);
        }
        if (current != null) {
            this.reclaimSessions(frameConnectionId);
            MessageHandler handler = this.messageHandler;
            if (handler != null) {
                handler.onConnectionReset(frameConnectionId);
            }
        }
    }

    private void reclaimSessions(String connectionId) {
        Set<String> toReclaim = Set.copyOf(this.claimedSessions);
        if (toReclaim.isEmpty()) {
            return;
        }
        long generation = this.connectionGeneration.get();
        log.info("Reconnect: re-claiming {} session(s) onto mcp_connection_id={} (generation {})", toReclaim.size(), connectionId, generation);
        for (String burpaiSessionId : toReclaim) {
            this.claimSession(burpaiSessionId).doOnError(err -> log.warn("Re-claim failed for session {}: {}", (Object)burpaiSessionId, (Object)err.getMessage())).onErrorResume(err -> {
                this.recycleForBackoffReconnect(generation, "re-claim exhausted for session " + burpaiSessionId);
                return Mono.empty();
            }).subscribe();
        }
    }

    private void handleConnectionClosed(Map<String, Object> envelope) {
        this.handleConnectionClosed(envelope, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void handleConnectionClosed(Map<String, Object> envelope, @Nullable String sourceConnectionId) {
        String s;
        String reason;
        Object reasonObj = envelope.get("reason");
        String string = reason = reasonObj instanceof String ? (s = (String)reasonObj) : null;
        if ("draining".equals(reason)) {
            ConnectionHandoverState.Draining current;
            SseConnection draining;
            String closedConnectionId = AccountScopedMcpSseHub.connectionIdFrom(envelope);
            if (sourceConnectionId != null && !sourceConnectionId.equals(closedConnectionId)) {
                log.info("Ignoring draining close whose frame id {} mismatches source generation {}", (Object)closedConnectionId, (Object)sourceConnectionId);
                return;
            }
            SseConnection sseConnection = draining = closedConnectionId == null ? null : this.drainingConnections.remove(closedConnectionId);
            if (draining == null) {
                log.info("Ignoring draining close for non-draining mcp_connection_id={}", (Object)closedConnectionId);
                return;
            }
            this.closeQuietly(draining, "close-drained").subscribe();
            ConnectionHandoverState currentState = this.handoverState.get();
            if (currentState instanceof ConnectionHandoverState.Draining && (current = (ConnectionHandoverState.Draining)currentState).drainingConnectionId().equals(closedConnectionId)) {
                this.handoverState.set(new ConnectionHandoverState.Active(current.activeConnectionId()));
            }
            this.emitTelemetry(new HandoverLifecycleEvent(HandoverLifecycleEvent.Phase.DRAIN, HandoverLifecycleEvent.Outcome.COMPLETED, HandoverLifecycleEvent.Reason.GATEWAY_DRAINING, Duration.ZERO, null));
            return;
        }
        if (!"replaced".equals(reason)) {
            log.warn("Ignoring non-terminal connection.closed reason={}", (Object)reason);
            return;
        }
        String displacedConnectionId = this.resolveDisplacedConnectionId(envelope);
        if (sourceConnectionId != null && !sourceConnectionId.equals(displacedConnectionId)) {
            log.info("Ignoring replaced close whose frame id {} mismatches source generation {}", (Object)displacedConnectionId, (Object)sourceConnectionId);
            return;
        }
        String currentConnectionId = this.mcpConnectionId.get();
        if (currentConnectionId == null || !currentConnectionId.equals(displacedConnectionId)) {
            log.info("Ignoring connection.closed reason=replaced for non-current mcp_connection_id={} (current={}); already superseded (e.g. our own reconnect)", (Object)displacedConnectionId, (Object)currentConnectionId);
            return;
        }
        if (!this.closed.compareAndSet(false, true)) {
            return;
        }
        this.handoverState.set(new ConnectionHandoverState.Closed());
        log.info("connection.closed reason=replaced mcp_connection_id={}; going terminal (no reconnect, no reclaim)", (Object)displacedConnectionId);
        MessageHandler handler = this.messageHandler;
        SseConnection connection = this.clearTerminalState("Hub closed: connection replaced");
        try {
            if (handler != null) {
                handler.onConnectionReplaced(displacedConnectionId);
            }
        }
        finally {
            if (connection != null) {
                connection.close().subscribe(unused -> {}, ex -> log.warn("close-on-replaced", (Throwable)ex));
            }
        }
    }

    private String resolveDisplacedConnectionId(Map<String, Object> envelope) {
        String fromFrame = AccountScopedMcpSseHub.connectionIdFrom(envelope);
        if (fromFrame != null) {
            return fromFrame;
        }
        String current = this.mcpConnectionId.get();
        if (current != null) {
            log.warn("connection.closed (replaced) missing mcp_connection_id; using current id");
            return current;
        }
        log.warn("connection.closed (replaced) missing mcp_connection_id and none recorded");
        return "";
    }

    private void handleMcpMessage(Map<String, Object> envelope, boolean mayResync, @Nullable String sourceConnectionId) throws Exception {
        String physicalConnectionId;
        String sessionId;
        Object sessionIdObj;
        if (mayResync) {
            this.resyncConnectionIdFromEnvelope(envelope);
        }
        if (!((sessionIdObj = envelope.get("mcp_session_id")) instanceof String) || (sessionId = (String)sessionIdObj).isBlank()) {
            log.warn("mcp.message missing mcp_session_id");
            return;
        }
        Object rawMessage = envelope.get("message");
        if (rawMessage == null) {
            log.warn("mcp.message missing 'message' for mcp_session_id={}", (Object)sessionId);
            return;
        }
        MessageHandler handler = this.messageHandler;
        if (handler == null) {
            log.warn("No message handler registered; dropping message for mcp_session_id={}", (Object)sessionId);
            return;
        }
        String messageJson = this.jsonMapper.writeValueAsString(rawMessage);
        McpSchema.JSONRPCMessage parsed = McpSchema.deserializeJsonRpcMessage(this.jsonMapper, messageJson);
        String string = physicalConnectionId = sourceConnectionId != null ? sourceConnectionId : AccountScopedMcpSseHub.connectionIdFrom(envelope);
        if (physicalConnectionId == null) {
            physicalConnectionId = this.mcpConnectionId.get();
        }
        if (physicalConnectionId == null) {
            log.warn("mcp.message missing physical connection id for session={}", (Object)sessionId);
            return;
        }
        handler.onMessage(physicalConnectionId, sessionId, parsed);
    }

    public static Builder builder() {
        return new Builder();
    }

    static final class RetryableTransportException
    extends RuntimeException {
        RetryableTransportException(String message) {
            super(message);
        }

        RetryableTransportException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    private static final class RecycleForBackoff
    extends RuntimeException {
        RecycleForBackoff(String message) {
            super(message, null, false, false);
        }
    }

    private final class CandidateSlot {
        private final String expectedActiveConnectionId;
        private final Sinks.One<String> accepted = Sinks.one();
        private final Sinks.Empty<Void> preparationFailure = Sinks.empty();
        private final AtomicReference<@Nullable String> connectionId = new AtomicReference();
        private final ArrayList<SseEvent> promotionEvents = new ArrayList();
        private CandidatePhase phase = CandidatePhase.PREPARING;

        private CandidateSlot(String expectedActiveConnectionId) {
            this.expectedActiveConnectionId = expectedActiveConnectionId;
        }

        private synchronized void handleEvent(SseEvent event) {
            switch (this.phase.ordinal()) {
                case 0: {
                    AccountScopedMcpSseHub.this.handleCandidateSseEvent(event, this);
                    break;
                }
                case 1: {
                    this.promotionEvents.add(event);
                    break;
                }
                case 2: {
                    AccountScopedMcpSseHub.this.handleSseEvent(event, this.connectionId.get());
                    break;
                }
            }
        }

        private synchronized void beginPromotion() {
            if (this.phase != CandidatePhase.PREPARING) {
                throw new IllegalStateException("Candidate failed before activation");
            }
            this.phase = CandidatePhase.PROMOTING;
        }

        private synchronized void completePromotion() {
            this.phase = CandidatePhase.PROMOTED;
            this.promotionEvents.forEach(event -> AccountScopedMcpSseHub.this.handleSseEvent((SseEvent)event, this.connectionId.get()));
            this.promotionEvents.clear();
        }

        private synchronized void failPreparation(RuntimeException error) {
            this.phase = CandidatePhase.ABORTED;
            this.accepted.tryEmitError(error);
            this.preparationFailure.tryEmitError(error);
        }

        private synchronized void abortPromotion() {
            this.phase = CandidatePhase.ABORTED;
            this.promotionEvents.clear();
        }
    }

    private static final class ActivationResultMismatch
    extends RuntimeException {
        ActivationResultMismatch(String field) {
            super("Activation result mismatch: " + field);
        }
    }

    @FunctionalInterface
    public static interface MessageHandler {
        public void onMessage(String var1, McpSchema.JSONRPCMessage var2);

        default public void onMessage(String physicalConnectionId, String mcpSessionId, McpSchema.JSONRPCMessage message) {
            this.onMessage(mcpSessionId, message);
        }

        default public void onConnectionReset(String newMcpConnectionId) {
        }

        default public void onConnectionDraining(String physicalConnectionId) {
        }

        default public void onConnectionReplaced(String mcpConnectionId) {
        }
    }

    public static final class Builder {
        private @Nullable McpNetworkProvider networkProvider;
        private @Nullable McpJsonMapper jsonMapper;
        private @Nullable String sseUrl;
        private @Nullable String postUrl;
        private @Nullable String claimUrlTemplate;
        private Supplier<Map<String, String>> headerSupplier = Map::of;
        private Supplier<@Nullable String> engagementIdSupplier = () -> null;
        private Retry transientRetry = TRANSIENT_RETRY;
        private Retry reconnectRetry = RECONNECT_RETRY;
        private Duration idleTimeout = DEFAULT_IDLE_TIMEOUT;
        private @Nullable Duration candidatePreparationTimeout;
        private @Nullable Scheduler reconnectScheduler;
        private HandoverTelemetrySink telemetrySink = HandoverTelemetrySink.noop();

        private Builder() {
        }

        public Builder networkProvider(McpNetworkProvider networkProvider) {
            this.networkProvider = networkProvider;
            return this;
        }

        public Builder jsonMapper(McpJsonMapper jsonMapper) {
            this.jsonMapper = jsonMapper;
            return this;
        }

        public Builder sseUrl(String sseUrl) {
            this.sseUrl = sseUrl;
            return this;
        }

        public Builder postUrl(String postUrl) {
            this.postUrl = postUrl;
            return this;
        }

        public Builder claimUrlTemplate(String claimUrlTemplate) {
            this.claimUrlTemplate = claimUrlTemplate;
            return this;
        }

        public Builder headerSupplier(Supplier<Map<String, String>> headerSupplier) {
            Objects.requireNonNull(headerSupplier, "headerSupplier");
            this.headerSupplier = () -> {
                Map result = (Map)headerSupplier.get();
                return result != null ? result : Map.of();
            };
            return this;
        }

        public Builder engagementIdSupplier(Supplier<@Nullable String> engagementIdSupplier) {
            this.engagementIdSupplier = Objects.requireNonNull(engagementIdSupplier, "engagementIdSupplier");
            return this;
        }

        Builder transientRetry(Retry transientRetry) {
            this.transientRetry = Objects.requireNonNull(transientRetry, "transientRetry");
            return this;
        }

        Builder reconnectRetry(Retry reconnectRetry) {
            this.reconnectRetry = Objects.requireNonNull(reconnectRetry, "reconnectRetry");
            return this;
        }

        Builder idleTimeout(Duration idleTimeout) {
            this.idleTimeout = Objects.requireNonNull(idleTimeout, "idleTimeout");
            return this;
        }

        public Builder candidatePreparationTimeout(Duration candidatePreparationTimeout) {
            Objects.requireNonNull(candidatePreparationTimeout, "candidatePreparationTimeout");
            if (candidatePreparationTimeout.isZero() || candidatePreparationTimeout.isNegative()) {
                throw new IllegalArgumentException("candidatePreparationTimeout must be greater than zero");
            }
            this.candidatePreparationTimeout = candidatePreparationTimeout;
            return this;
        }

        Builder reconnectScheduler(Scheduler reconnectScheduler) {
            this.reconnectScheduler = Objects.requireNonNull(reconnectScheduler, "reconnectScheduler");
            return this;
        }

        public Builder telemetrySink(HandoverTelemetrySink telemetrySink) {
            this.telemetrySink = Objects.requireNonNull(telemetrySink, "telemetrySink");
            return this;
        }

        public AccountScopedMcpSseHub build() {
            Scheduler injected = this.reconnectScheduler;
            boolean ownsScheduler = injected == null;
            Scheduler scheduler = injected != null ? injected : Schedulers.newSingle("mcp-sse-reconnect", true);
            return new AccountScopedMcpSseHub(Objects.requireNonNull(this.networkProvider, "networkProvider is required"), Objects.requireNonNull(this.jsonMapper, "jsonMapper is required"), Objects.requireNonNull(this.sseUrl, "sseUrl is required"), Objects.requireNonNull(this.postUrl, "postUrl is required"), Objects.requireNonNull(this.claimUrlTemplate, "claimUrlTemplate is required"), this.headerSupplier, this.engagementIdSupplier, this.transientRetry, this.reconnectRetry, this.idleTimeout, this.candidatePreparationTimeout == null ? this.idleTimeout : this.candidatePreparationTimeout, scheduler, ownsScheduler, this.telemetrySink);
        }
    }

    private record PreparedPost(String body, Map<String, String> headers) {
    }

    private static final class ActivationRejected
    extends RuntimeException {
        ActivationRejected(int status) {
            super("Activation failed: HTTP " + status);
        }
    }

    private static final class CandidateTerminatedException
    extends IllegalStateException {
        private final SseConnection.TerminationReason reason;

        private CandidateTerminatedException(SseConnection.TerminationReason reason) {
            super("Candidate terminated: " + String.valueOf((Object)reason));
            this.reason = reason;
        }
    }

    private static enum CandidatePhase {
        PREPARING,
        PROMOTING,
        PROMOTED,
        ABORTED;

    }
}

