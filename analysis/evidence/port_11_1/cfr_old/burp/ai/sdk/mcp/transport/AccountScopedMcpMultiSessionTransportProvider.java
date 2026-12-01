/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import burp.ai.sdk.mcp.transport.AccountScopedMcpTransport;
import burp.ai.sdk.mcp.transport.McpRequestContext;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.TypeRef;
import io.modelcontextprotocol.spec.McpSchema;
import io.modelcontextprotocol.spec.McpStreamableServerSession;
import io.modelcontextprotocol.spec.McpStreamableServerTransport;
import io.modelcontextprotocol.spec.McpStreamableServerTransportProvider;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Sinks;

public final class AccountScopedMcpMultiSessionTransportProvider
implements McpStreamableServerTransportProvider,
AccountScopedMcpSseHub.MessageHandler {
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpMultiSessionTransportProvider.class);
    private static final Duration INIT_RESPONSE_BUDGET = Duration.ofMillis(1500L);
    private final AccountScopedMcpSseHub hub;
    private final McpJsonMapper jsonMapper;
    private final @Nullable ConnectionReplacedListener connectionReplacedListener;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final AtomicReference<@Nullable McpStreamableServerSession.Factory> sessionFactory = new AtomicReference();
    private final ConcurrentMap<String, SessionEntry> sessions = new ConcurrentHashMap<String, SessionEntry>();

    private AccountScopedMcpMultiSessionTransportProvider(AccountScopedMcpSseHub hub, McpJsonMapper jsonMapper, @Nullable ConnectionReplacedListener connectionReplacedListener) {
        this.hub = hub;
        this.jsonMapper = jsonMapper;
        this.connectionReplacedListener = connectionReplacedListener;
    }

    public void register() {
        this.hub.setMessageHandler(this);
    }

    @Override
    public void setSessionFactory(McpStreamableServerSession.Factory factory) {
        this.sessionFactory.set(factory);
    }

    @Override
    public List<String> protocolVersions() {
        return List.of("2024-11-05", "2025-03-26", "2025-06-18", "2025-11-25");
    }

    @Override
    public Mono<Void> notifyClients(String method, @Nullable Object params) {
        if (this.closed.get()) {
            return Mono.empty();
        }
        return Flux.fromIterable(this.sessions.values()).flatMap(entry -> {
            McpStreamableServerSession active = entry.session.get();
            if (active == null) {
                return Mono.empty();
            }
            return active.sendNotification(method, params).onErrorResume(err -> {
                log.error("Failed to notify session {}: {}", entry.mcpSessionId, err.getMessage(), err);
                return Mono.empty();
            });
        }).then();
    }

    @Override
    public Mono<Void> closeGracefully() {
        this.closed.set(true);
        this.hub.setMessageHandler(null);
        return Flux.fromIterable(this.sessions.values()).flatMap(this::closeEntry).then();
    }

    private Mono<Void> closeEntry(SessionEntry entry) {
        McpStreamableServerSession active = entry.session.getAndSet(null);
        Mono sessionClose = active != null ? active.closeGracefully().onErrorResume(err -> {
            log.warn("Error closing session {}", (Object)entry.mcpSessionId, err);
            return Mono.empty();
        }) : Mono.empty();
        return sessionClose.then(entry.transport.closeGracefully()).doFinally(sig -> this.sessions.remove(entry.mcpSessionId));
    }

    @Override
    public void onConnectionReset(String newMcpConnectionId) {
        if (this.closed.get()) {
            return;
        }
        log.info("MCP connection reset (mcp_connection_id={}); discarding stale sessions so the next initialize starts clean", (Object)newMcpConnectionId);
        for (SessionEntry entry : this.sessions.values()) {
            entry.initEpoch.incrementAndGet();
            entry.initInProgress.set(false);
            McpStreamableServerSession stale = entry.session.getAndSet(null);
            if (stale != null) {
                stale.closeGracefully().onErrorResume(err -> Mono.empty()).subscribe();
            }
            entry.initDone.get().tryEmitEmpty();
        }
    }

    @Override
    public void onConnectionReplaced(String mcpConnectionId) {
        if (!this.closed.compareAndSet(false, true)) {
            return;
        }
        log.info("MCP connection replaced (mcp_connection_id={}); another client superseded this engagement. Disposing all sessions; the hub will not reconnect.", (Object)mcpConnectionId);
        for (SessionEntry entry : this.sessions.values()) {
            entry.initEpoch.incrementAndGet();
            entry.initInProgress.set(false);
            entry.initDone.get().tryEmitEmpty();
            this.closeEntry(entry).onErrorResume(err -> Mono.empty()).subscribe();
        }
        ConnectionReplacedListener listener = this.connectionReplacedListener;
        if (listener != null) {
            try {
                listener.onConnectionReplaced(mcpConnectionId);
            }
            catch (RuntimeException e) {
                log.warn("connectionReplacedListener threw", e);
            }
        }
    }

    @Override
    public void onMessage(String mcpSessionId, McpSchema.JSONRPCMessage message) {
        McpSchema.JSONRPCRequest request;
        if (this.closed.get()) {
            return;
        }
        if (message instanceof McpSchema.JSONRPCRequest && "initialize".equals((request = (McpSchema.JSONRPCRequest)message).method())) {
            this.handleInitialize(mcpSessionId, request);
            return;
        }
        SessionEntry entry = (SessionEntry)this.sessions.get(mcpSessionId);
        if (entry == null) {
            log.warn("No session for mcpSessionId={} when routing {}", (Object)mcpSessionId, (Object)AccountScopedMcpMultiSessionTransportProvider.describe(message));
            return;
        }
        this.dispatch(entry, message);
    }

    private void dispatch(SessionEntry entry, McpSchema.JSONRPCMessage message) {
        if (message instanceof McpSchema.JSONRPCRequest) {
            McpSchema.JSONRPCRequest request = (McpSchema.JSONRPCRequest)message;
            this.routeRequest(entry, request);
            return;
        }
        if (message instanceof McpSchema.JSONRPCNotification) {
            McpSchema.JSONRPCNotification notification = (McpSchema.JSONRPCNotification)message;
            McpStreamableServerSession active = entry.session.get();
            if (active == null) {
                log.warn("Dropping notification for session {} without active session", (Object)entry.mcpSessionId);
                return;
            }
            active.accept(notification).onErrorResume(err -> {
                log.error("Notification handling failed for session {}", (Object)entry.mcpSessionId, err);
                return Mono.empty();
            }).subscribe();
            return;
        }
        if (message instanceof McpSchema.JSONRPCResponse) {
            McpSchema.JSONRPCResponse response = (McpSchema.JSONRPCResponse)message;
            McpStreamableServerSession active = entry.session.get();
            if (active == null) {
                log.warn("Dropping response for session {} without active session", (Object)entry.mcpSessionId);
                return;
            }
            active.accept(response).onErrorResume(err -> {
                log.error("Response handling failed for session {}", (Object)entry.mcpSessionId, err);
                return Mono.empty();
            }).subscribe();
        }
    }

    private void routeRequest(SessionEntry entry, McpSchema.JSONRPCRequest request) {
        McpStreamableServerSession active = entry.session.get();
        if (active != null && !entry.initInProgress.get()) {
            active.responseStream(request, AccountScopedMcpMultiSessionTransportProvider.perRequestTransport(entry)).onErrorResume(err -> {
                log.error("responseStream failed for session {}", (Object)entry.mcpSessionId, err);
                return Mono.empty();
            }).contextWrite(ctx -> McpRequestContext.withSessionId(ctx, entry.mcpSessionId)).subscribe();
            return;
        }
        Sinks.Empty<Void> done = entry.initDone.get();
        if (entry.initInProgress.get()) {
            done.asMono().then(Mono.fromSupplier(entry.session::get)).flatMap(s2 -> {
                if (s2 == null) {
                    log.warn("Init completed but session is null for {}, dropping {}", (Object)entry.mcpSessionId, (Object)request.method());
                    return Mono.empty();
                }
                return s2.responseStream(request, AccountScopedMcpMultiSessionTransportProvider.perRequestTransport(entry)).onErrorResume(err -> {
                    log.error("responseStream failed for session {}", (Object)entry.mcpSessionId, err);
                    return Mono.empty();
                });
            }).onErrorResume(err -> Mono.empty()).contextWrite(ctx -> McpRequestContext.withSessionId(ctx, entry.mcpSessionId)).subscribe();
            return;
        }
        log.warn("No session for {} when routing request method={}", (Object)entry.mcpSessionId, (Object)request.method());
    }

    private static McpStreamableServerTransport perRequestTransport(final SessionEntry entry) {
        return new McpStreamableServerTransport(){

            @Override
            public Mono<Void> sendMessage(McpSchema.JSONRPCMessage message) {
                return entry.transport.sendMessage(message);
            }

            @Override
            public Mono<Void> sendMessage(McpSchema.JSONRPCMessage message, @Nullable String messageId) {
                return entry.transport.sendMessage(message, messageId);
            }

            @Override
            public <T> T unmarshalFrom(Object data, TypeRef<T> typeRef) {
                return entry.transport.unmarshalFrom(data, typeRef);
            }

            @Override
            public Mono<Void> closeGracefully() {
                return Mono.empty();
            }

            @Override
            public void close() {
            }
        };
    }

    private void handleInitialize(String mcpSessionId, McpSchema.JSONRPCRequest request) {
        McpStreamableServerSession.Factory factory = this.sessionFactory.get();
        if (factory == null) {
            log.error("Session factory not set; cannot initialize session {}", (Object)mcpSessionId);
            return;
        }
        SessionEntry entry = this.sessions.computeIfAbsent(mcpSessionId, id -> new SessionEntry((String)id, this.hub, this.jsonMapper));
        long myEpoch = entry.initEpoch.incrementAndGet();
        entry.initInProgress.set(true);
        Sinks.Empty<Void> thisCycleDone = Sinks.empty();
        entry.initDone.set(thisCycleDone);
        try {
            if (request.params() == null) {
                log.error("Initialize missing params for session {}", (Object)mcpSessionId);
                AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone);
                return;
            }
            McpSchema.InitializeRequest initRequest = this.jsonMapper.convertValue(request.params(), new TypeRef<McpSchema.InitializeRequest>(this){});
            McpStreamableServerSession.McpStreamableServerSessionInit init = factory.startSession(initRequest);
            if (init == null) {
                log.error("Session factory returned null for {}", (Object)mcpSessionId);
                AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone);
                return;
            }
            init.initResult().flatMap(result -> {
                if (this.closed.get() || entry.initEpoch.get() != myEpoch) {
                    return init.session().closeGracefully().onErrorResume(err -> Mono.empty());
                }
                McpStreamableServerSession previous = entry.session.getAndSet(init.session());
                if (previous != null) {
                    previous.closeGracefully().onErrorResume(err -> Mono.empty()).subscribe();
                }
                if (this.closed.get() || this.sessions.get(mcpSessionId) != entry) {
                    entry.session.compareAndSet(init.session(), null);
                    AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone);
                    return init.session().closeGracefully().onErrorResume(err -> Mono.empty());
                }
                AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone);
                McpSchema.JSONRPCResponse response = new McpSchema.JSONRPCResponse("2.0", request.id(), result, null);
                return this.hub.claimSession(mcpSessionId).onErrorResume(err -> {
                    log.warn("Claim failed for session {}: {}", (Object)mcpSessionId, (Object)err.getMessage());
                    return Mono.empty();
                }).then(entry.transport.sendMessage(response)).onErrorResume(err -> {
                    log.warn("Initialize response send failed for session {}: {}", (Object)mcpSessionId, (Object)err.getMessage());
                    return Mono.empty();
                });
            }).timeout(INIT_RESPONSE_BUDGET).onErrorResume(err -> {
                log.error("Initialize failed for session {}", (Object)mcpSessionId, err);
                if (entry.initEpoch.get() != myEpoch) {
                    return init.session().closeGracefully().onErrorResume(closeErr -> Mono.empty());
                }
                entry.session.set(null);
                McpSchema.JSONRPCResponse errorResponse = new McpSchema.JSONRPCResponse("2.0", request.id(), null, new McpSchema.JSONRPCResponse.JSONRPCError(-32603, "initialize failed", null));
                return entry.transport.sendMessage(errorResponse).onErrorResume(sendErr -> Mono.empty()).then(init.session().closeGracefully().onErrorResume(closeErr -> Mono.empty()));
            }).doFinally(sig -> AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone)).subscribe();
        }
        catch (Exception e) {
            AccountScopedMcpMultiSessionTransportProvider.finishCycle(entry, myEpoch, thisCycleDone);
            log.error("Initialize threw for session {}", (Object)mcpSessionId, (Object)e);
        }
    }

    private static void finishCycle(SessionEntry entry, long myEpoch, Sinks.Empty<Void> cycleDone) {
        if (entry.initEpoch.get() == myEpoch) {
            entry.initInProgress.set(false);
        }
        cycleDone.tryEmitEmpty();
    }

    int sessionCount() {
        return this.sessions.size();
    }

    private static String describe(McpSchema.JSONRPCMessage message) {
        if (message instanceof McpSchema.JSONRPCRequest) {
            McpSchema.JSONRPCRequest req = (McpSchema.JSONRPCRequest)message;
            return "request method=" + req.method();
        }
        if (message instanceof McpSchema.JSONRPCNotification) {
            McpSchema.JSONRPCNotification n = (McpSchema.JSONRPCNotification)message;
            return "notification method=" + n.method();
        }
        if (message instanceof McpSchema.JSONRPCResponse) {
            return "response";
        }
        return message.getClass().getSimpleName();
    }

    public static Builder builder() {
        return new Builder();
    }

    @FunctionalInterface
    public static interface ConnectionReplacedListener {
        public void onConnectionReplaced(String var1);
    }

    private static final class SessionEntry {
        final String mcpSessionId;
        final AccountScopedMcpTransport transport;
        final AtomicReference<@Nullable McpStreamableServerSession> session = new AtomicReference();
        final AtomicBoolean initInProgress = new AtomicBoolean(false);
        final AtomicReference<Sinks.Empty<Void>> initDone = new AtomicReference(Sinks.empty());
        final AtomicLong initEpoch = new AtomicLong(0L);

        SessionEntry(String mcpSessionId, AccountScopedMcpSseHub hub, McpJsonMapper jsonMapper) {
            this.mcpSessionId = mcpSessionId;
            this.transport = new AccountScopedMcpTransport(mcpSessionId, hub, jsonMapper);
        }
    }

    public static final class Builder {
        private @Nullable AccountScopedMcpSseHub hub;
        private @Nullable McpJsonMapper jsonMapper;
        private @Nullable ConnectionReplacedListener connectionReplacedListener;

        private Builder() {
        }

        public Builder hub(AccountScopedMcpSseHub hub) {
            this.hub = hub;
            return this;
        }

        public Builder jsonMapper(McpJsonMapper jsonMapper) {
            this.jsonMapper = jsonMapper;
            return this;
        }

        public Builder connectionReplacedListener(ConnectionReplacedListener connectionReplacedListener) {
            this.connectionReplacedListener = connectionReplacedListener;
            return this;
        }

        public AccountScopedMcpMultiSessionTransportProvider build() {
            return new AccountScopedMcpMultiSessionTransportProvider(Objects.requireNonNull(this.hub, "hub is required"), Objects.requireNonNull(this.jsonMapper, "jsonMapper is required"), this.connectionReplacedListener);
        }
    }
}

