/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import burp.ai.sdk.mcp.transport.AccountScopedMcpTransport;
import burp.ai.sdk.mcp.transport.PersistentTransportDecorator;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.TypeRef;
import io.modelcontextprotocol.spec.McpSchema;
import io.modelcontextprotocol.spec.McpStreamableServerSession;
import io.modelcontextprotocol.spec.McpStreamableServerTransportProvider;
import java.time.Duration;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public final class AccountScopedMcpTransportProvider
implements McpStreamableServerTransportProvider {
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpTransportProvider.class);
    private final AccountScopedMcpSseHub hub;
    private final McpJsonMapper jsonMapper;
    private final String mcpSessionId;
    private final AccountScopedMcpTransport transport;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final AtomicReference<@Nullable McpStreamableServerSession.Factory> sessionFactory = new AtomicReference();
    private final AtomicReference<@Nullable McpStreamableServerSession> session = new AtomicReference();
    private final AtomicBoolean initInProgress = new AtomicBoolean(false);

    private AccountScopedMcpTransportProvider(AccountScopedMcpSseHub hub, McpJsonMapper jsonMapper, String mcpSessionId) {
        this.hub = hub;
        this.jsonMapper = jsonMapper;
        this.mcpSessionId = mcpSessionId;
        this.transport = new AccountScopedMcpTransport(mcpSessionId, hub, jsonMapper);
    }

    @Override
    public void setSessionFactory(McpStreamableServerSession.Factory factory) {
        this.sessionFactory.set(factory);
    }

    @Override
    public List<String> protocolVersions() {
        return List.of("2024-11-05", "2025-03-26", "2025-06-18", "2025-11-25");
    }

    public String mcpSessionId() {
        return this.mcpSessionId;
    }

    public Mono<Void> connect() {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Provider is closed"));
        }
        this.hub.registerSession(this.mcpSessionId, this::onInboundMessage);
        return this.hub.claimSession(this.mcpSessionId);
    }

    @Override
    public Mono<Void> notifyClients(String method, @Nullable Object params) {
        if (this.closed.get()) {
            return Mono.empty();
        }
        McpStreamableServerSession active = this.session.get();
        if (active == null) {
            return Mono.empty();
        }
        return active.sendNotification(method, params).onErrorResume(err -> {
            log.error("Failed to notify session {}: {}", this.mcpSessionId, err.getMessage(), err);
            return Mono.empty();
        });
    }

    @Override
    public Mono<Void> closeGracefully() {
        this.closed.set(true);
        this.hub.unregisterSession(this.mcpSessionId);
        McpStreamableServerSession active = this.session.getAndSet(null);
        Mono sessionClose = active != null ? active.closeGracefully().onErrorResume(err -> {
            log.warn("Error closing session {}", (Object)this.mcpSessionId, err);
            return Mono.empty();
        }) : Mono.empty();
        return sessionClose.then(this.transport.closeGracefully());
    }

    private void onInboundMessage(McpSchema.JSONRPCMessage message) {
        if (this.closed.get()) {
            return;
        }
        if (message instanceof McpSchema.JSONRPCRequest) {
            McpSchema.JSONRPCRequest request = (McpSchema.JSONRPCRequest)message;
            if ("initialize".equals(request.method())) {
                this.handleInitialize(request);
            } else {
                this.routeRequest(request);
            }
        } else if (message instanceof McpSchema.JSONRPCNotification) {
            McpSchema.JSONRPCNotification notification = (McpSchema.JSONRPCNotification)message;
            McpStreamableServerSession active = this.session.get();
            if (active != null) {
                active.accept(notification).onErrorResume(err -> {
                    log.error("Notification handling failed for session {}", (Object)this.mcpSessionId, err);
                    return Mono.empty();
                }).subscribe();
            }
        } else if (message instanceof McpSchema.JSONRPCResponse) {
            McpSchema.JSONRPCResponse response = (McpSchema.JSONRPCResponse)message;
            McpStreamableServerSession active = this.session.get();
            if (active != null) {
                active.accept(response).onErrorResume(err -> {
                    log.error("Response handling failed for session {}", (Object)this.mcpSessionId, err);
                    return Mono.empty();
                }).subscribe();
            }
        }
    }

    private void routeRequest(McpSchema.JSONRPCRequest request) {
        McpStreamableServerSession active = this.session.get();
        if (active == null) {
            log.warn("No session for {} when routing request method={}", (Object)this.mcpSessionId, (Object)request.method());
            return;
        }
        active.responseStream(request, new PersistentTransportDecorator(this.transport)).onErrorResume(err -> {
            log.error("responseStream failed for session {}", (Object)this.mcpSessionId, err);
            return Mono.empty();
        }).subscribe();
    }

    private void handleInitialize(McpSchema.JSONRPCRequest request) {
        McpStreamableServerSession.Factory factory = this.sessionFactory.get();
        if (factory == null) {
            log.error("Session factory not set; cannot initialize session {}", (Object)this.mcpSessionId);
            return;
        }
        if (!this.initInProgress.compareAndSet(false, true)) {
            log.warn("Concurrent initialize ignored for session {}", (Object)this.mcpSessionId);
            return;
        }
        try {
            if (request.params() == null) {
                log.error("Initialize missing params for session {}", (Object)this.mcpSessionId);
                this.initInProgress.set(false);
                return;
            }
            McpSchema.InitializeRequest initRequest = this.jsonMapper.convertValue(request.params(), new TypeRef<McpSchema.InitializeRequest>(this){});
            McpStreamableServerSession.McpStreamableServerSessionInit init = factory.startSession(initRequest);
            if (init == null) {
                log.error("Session factory returned null for {}", (Object)this.mcpSessionId);
                this.initInProgress.set(false);
                return;
            }
            init.initResult().timeout(Duration.ofSeconds(30L)).flatMap(result -> {
                if (this.closed.get()) {
                    return init.session().closeGracefully().then(this.transport.closeGracefully());
                }
                McpStreamableServerSession previous = this.session.getAndSet(init.session());
                if (previous != null) {
                    previous.closeGracefully().onErrorResume(err -> Mono.empty()).subscribe();
                }
                McpSchema.JSONRPCResponse response = new McpSchema.JSONRPCResponse("2.0", request.id(), result, null);
                return this.transport.sendMessage(response);
            }).onErrorResume(err -> {
                log.error("Initialize failed for session {}", (Object)this.mcpSessionId, err);
                this.session.set(null);
                return init.session().closeGracefully().onErrorResume(closeErr -> Mono.empty()).then(this.transport.closeGracefully());
            }).doFinally(sig -> this.initInProgress.set(false)).subscribe();
        }
        catch (Exception e) {
            this.initInProgress.set(false);
            log.error("Initialize threw for session {}", (Object)this.mcpSessionId, (Object)e);
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private @Nullable AccountScopedMcpSseHub hub;
        private @Nullable McpJsonMapper jsonMapper;
        private @Nullable String mcpSessionId;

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

        public Builder mcpSessionId(String mcpSessionId) {
            this.mcpSessionId = mcpSessionId;
            return this;
        }

        public AccountScopedMcpTransportProvider build() {
            return new AccountScopedMcpTransportProvider(Objects.requireNonNull(this.hub, "hub is required"), Objects.requireNonNull(this.jsonMapper, "jsonMapper is required"), Objects.requireNonNull(this.mcpSessionId, "mcpSessionId is required"));
        }
    }
}

