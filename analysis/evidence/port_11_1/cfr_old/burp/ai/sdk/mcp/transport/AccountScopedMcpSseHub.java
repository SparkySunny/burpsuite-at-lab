/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.burpai.spec.dto.McpEnvelope;
import burp.ai.sdk.burpai.sse.SseLineBuffer;
import burp.ai.sdk.common.transport.SseEvent;
import burp.ai.sdk.common.transport.SseEventParser;
import burp.ai.sdk.common.util.DisposableTracker;
import burp.ai.sdk.mcp.network.McpNetworkProvider;
import burp.ai.sdk.mcp.network.PostResponse;
import burp.ai.sdk.mcp.network.SseConnection;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.spec.McpSchema;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.retry.Retry;

public final class AccountScopedMcpSseHub {
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpSseHub.class);
    private static final int HTTP_CONFLICT = 409;
    private static final int HTTP_FORBIDDEN = 403;
    private static final String CONNECTION_MISMATCH_BODY = "Connection not owned by account";
    private static final Set<Integer> RETRYABLE_TRANSPORT_STATUS = Set.of(Integer.valueOf(502), Integer.valueOf(503), Integer.valueOf(504));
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
    private final AtomicReference<@Nullable SseConnection> sseConnectionRef = new AtomicReference();
    private final AtomicReference<@Nullable String> mcpConnectionId = new AtomicReference();
    private final AtomicReference<@Nullable Sinks.One<String>> connectionAcceptedSink = new AtomicReference();
    private final ConcurrentHashMap<String, McpMessageHandler> handlers = new ConcurrentHashMap();
    private volatile @Nullable MessageHandler messageHandler;
    private final Set<String> claimedSessions = ConcurrentHashMap.newKeySet();
    private final Set<String> supersededConnectionIds = ConcurrentHashMap.newKeySet();
    private final Retry transientRetry;
    private final Retry reconnectRetry;
    private final Duration idleTimeout;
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

    private AccountScopedMcpSseHub(McpNetworkProvider networkProvider, McpJsonMapper jsonMapper, String sseUrl, String postUrl, String claimUrlTemplate, Supplier<Map<String, String>> headerSupplier, Supplier<@Nullable String> engagementIdSupplier, Retry transientRetry, Retry reconnectRetry, Duration idleTimeout, Scheduler reconnectScheduler, boolean ownsScheduler) {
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
        this.reconnectScheduler = reconnectScheduler;
        this.ownsScheduler = ownsScheduler;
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
        this.armIdleWatchdog(connection, lifetime, generation);
        log.info("Account-scoped MCP SSE connected to {} (generation {})", (Object)this.sseUrl, (Object)generation);
        return Mono.empty();
    }

    private void recycleForBackoffReconnect(long generation, String reason) {
        Sinks.Empty<Void> lifetime;
        if (this.closed.get() || this.connectionGeneration.get() != generation) {
            log.debug("Skipping stale/closed recycle (captured generation {}, current {}): {}", generation, this.connectionGeneration.get(), reason);
            return;
        }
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

    public void setMessageHandler(@Nullable MessageHandler handler) {
        this.messageHandler = handler;
    }

    public void registerSession(String mcpSessionId, McpMessageHandler handler) {
        Objects.requireNonNull(mcpSessionId, "mcpSessionId");
        Objects.requireNonNull(handler, "handler");
        this.handlers.put(mcpSessionId, handler);
    }

    public void unregisterSession(String mcpSessionId) {
        this.handlers.remove(mcpSessionId);
    }

    public Mono<Void> sendForSession(String mcpSessionId, McpSchema.JSONRPCMessage message) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Hub is closed"));
        }
        return this.sendForSessionWithConflictRetry(mcpSessionId, message).retryWhen(this.transientRetry);
    }

    private Mono<Void> sendForSessionWithConflictRetry(String mcpSessionId, McpSchema.JSONRPCMessage message) {
        return this.postForSession(mcpSessionId, message).flatMap(resp -> {
            if (resp.statusCode() == 409) {
                log.info("MCP POST 409 for session {}; re-claiming and retrying", (Object)mcpSessionId);
                return this.claimSession(mcpSessionId).then(this.postForSession(mcpSessionId, message)).flatMap(AccountScopedMcpSseHub::completeOrPostError);
            }
            return AccountScopedMcpSseHub.completeOrPostError(resp);
        });
    }

    private Mono<PostResponse> postForSession(String mcpSessionId, McpSchema.JSONRPCMessage message) {
        String connectionId = this.mcpConnectionId.get();
        if (connectionId == null) {
            return Mono.error(new IllegalStateException("connection.accepted has not arrived yet"));
        }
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
        HashMap<String, String> headers = new HashMap<String, String>(this.headerSupplier.get());
        headers.put("Content-Type", "application/json");
        headers.put("X-MCP-Connection-Id", connectionId);
        String url = this.claimUrlTemplate.replace("{burpai_session_id}", burpaiSessionId);
        return Mono.defer(() -> this.networkProvider.sendPost(url, "", headers)).onErrorMap(err -> new RetryableTransportException("Session claim transport error: " + err.getMessage(), (Throwable)err)).flatMap(resp -> {
            int status = resp.statusCode();
            if (RETRYABLE_TRANSPORT_STATUS.contains(status)) {
                return Mono.error(new RetryableTransportException("Session claim failed: HTTP " + status));
            }
            if (AccountScopedMcpSseHub.isConnectionMismatch(resp)) {
                return this.recycleForConnectionMismatch(connectionId, "Session claim for " + burpaiSessionId);
            }
            if (status >= 400) {
                return Mono.error(new RuntimeException("Session claim failed: HTTP " + status));
            }
            this.claimedSessions.add(burpaiSessionId);
            return Mono.empty();
        }).retryWhen(this.transientRetry);
    }

    public Mono<Void> closeGracefully() {
        this.closed.set(true);
        SseConnection connection = this.clearTerminalState("Hub closed before connection.accepted");
        if (connection == null) {
            return Mono.empty();
        }
        return connection.close();
    }

    private @Nullable SseConnection clearTerminalState(String pendingConnectError) {
        this.disposables.close();
        if (this.ownsScheduler) {
            this.reconnectScheduler.dispose();
        }
        this.messageHandler = null;
        this.handlers.clear();
        this.claimedSessions.clear();
        this.supersededConnectionIds.clear();
        Sinks.One pending = this.connectionAcceptedSink.getAndSet(null);
        if (pending != null) {
            pending.tryEmitError(new IllegalStateException(pendingConnectError));
        }
        return this.sseConnectionRef.getAndSet(null);
    }

    private void handleSseEvent(SseEvent event) {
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
                this.handleConnectionClosed(outer);
                return;
            }
            if ("mcp.message".equals(type)) {
                this.handleMcpMessage(outer);
                return;
            }
            log.warn("Unknown SSE envelope type: {}", type);
        }
        catch (Exception e) {
            log.error("Failed to process SSE event: {}", (Object)e.getMessage(), (Object)e);
        }
    }

    private static @Nullable String connectionIdFrom(Map<String, Object> envelope) {
        String s2;
        Object connectionIdObj = envelope.get("mcp_connection_id");
        return connectionIdObj instanceof String && !(s2 = (String)connectionIdObj).isBlank() ? s2 : null;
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
            this.supersededConnectionIds.add(previousConnectionId);
        }
        this.mcpConnectionId.set(connectionId);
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

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void handleConnectionClosed(Map<String, Object> envelope) {
        String s2;
        String reason;
        Object reasonObj = envelope.get("reason");
        String string = reason = reasonObj instanceof String ? (s2 = (String)reasonObj) : null;
        if (!"replaced".equals(reason)) {
            log.warn("Ignoring non-terminal connection.closed reason={}", (Object)reason);
            return;
        }
        String displacedConnectionId = this.resolveDisplacedConnectionId(envelope);
        String currentConnectionId = this.mcpConnectionId.get();
        if (currentConnectionId == null || !currentConnectionId.equals(displacedConnectionId)) {
            log.info("Ignoring connection.closed reason=replaced for non-current mcp_connection_id={} (current={}); already superseded (e.g. our own reconnect)", (Object)displacedConnectionId, (Object)currentConnectionId);
            return;
        }
        if (!this.closed.compareAndSet(false, true)) {
            return;
        }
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

    private void handleMcpMessage(Map<String, Object> envelope) throws Exception {
        String sessionId;
        this.resyncConnectionIdFromEnvelope(envelope);
        Object sessionIdObj = envelope.get("mcp_session_id");
        if (!(sessionIdObj instanceof String) || (sessionId = (String)sessionIdObj).isBlank()) {
            log.warn("mcp.message missing mcp_session_id");
            return;
        }
        Object rawMessage = envelope.get("message");
        if (rawMessage == null) {
            log.warn("mcp.message missing 'message' for mcp_session_id={}", (Object)sessionId);
            return;
        }
        McpMessageHandler perSession = this.handlers.get(sessionId);
        MessageHandler handler = this.messageHandler;
        if (perSession == null && handler == null) {
            log.warn("No message handler registered; dropping message for mcp_session_id={}", (Object)sessionId);
            return;
        }
        String messageJson = this.jsonMapper.writeValueAsString(rawMessage);
        McpSchema.JSONRPCMessage parsed = McpSchema.deserializeJsonRpcMessage(this.jsonMapper, messageJson);
        if (perSession != null) {
            perSession.onMessage(parsed);
        } else if (handler != null) {
            handler.onMessage(sessionId, parsed);
        }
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

    @FunctionalInterface
    public static interface MessageHandler {
        public void onMessage(String var1, McpSchema.JSONRPCMessage var2);

        default public void onConnectionReset(String newMcpConnectionId) {
        }

        default public void onConnectionReplaced(String mcpConnectionId) {
        }
    }

    @FunctionalInterface
    public static interface McpMessageHandler {
        public void onMessage(McpSchema.JSONRPCMessage var1);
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
        private @Nullable Scheduler reconnectScheduler;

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

        Builder reconnectScheduler(Scheduler reconnectScheduler) {
            this.reconnectScheduler = Objects.requireNonNull(reconnectScheduler, "reconnectScheduler");
            return this;
        }

        public AccountScopedMcpSseHub build() {
            Scheduler injected = this.reconnectScheduler;
            boolean ownsScheduler = injected == null;
            Scheduler scheduler = injected != null ? injected : Schedulers.newSingle("mcp-sse-reconnect", true);
            return new AccountScopedMcpSseHub(Objects.requireNonNull(this.networkProvider, "networkProvider is required"), Objects.requireNonNull(this.jsonMapper, "jsonMapper is required"), Objects.requireNonNull(this.sseUrl, "sseUrl is required"), Objects.requireNonNull(this.postUrl, "postUrl is required"), Objects.requireNonNull(this.claimUrlTemplate, "claimUrlTemplate is required"), this.headerSupplier, this.engagementIdSupplier, this.transientRetry, this.reconnectRetry, this.idleTimeout, scheduler, ownsScheduler);
        }
    }

    private record PreparedPost(String body, Map<String, String> headers) {
    }
}

