/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import burp.ai.sdk.mcp.transport.McpRequestContext;
import io.modelcontextprotocol.common.McpTransportContext;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.TypeRef;
import io.modelcontextprotocol.server.McpStatelessServerHandler;
import io.modelcontextprotocol.spec.McpError;
import io.modelcontextprotocol.spec.McpSchema;
import io.modelcontextprotocol.spec.McpStatelessServerTransport;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

public final class AccountScopedMcpStatelessTransport
implements McpStatelessServerTransport,
AccountScopedMcpSseHub.MessageHandler {
    public static final String VERSION = "2026-07-28";
    public static final String CAPABILITY = "mcp-2026-07-28";
    public static final String PROGRESS = "burpai.mcp.progress";
    private static final String PREFIX = "io.modelcontextprotocol/";
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpStatelessTransport.class);
    private static final Set<String> METHODS = Set.of("tools/list", "tools/call", "resources/list", "resources/templates/list", "resources/read", "prompts/list", "prompts/get", "completion/complete");
    private final AccountScopedMcpSseHub hub;
    private final Consumer<String> connectionReplacedListener;
    private final McpSchema.Implementation serverInfo;
    private final McpJsonMapper mapper;
    private final Map<String, Object> capabilities;
    private final Map<String, Function<Map<String, Object>, Mono<Map<String, Object>>>> extensions;
    private final ConcurrentHashMap<Call, ActiveCall> calls = new ConcurrentHashMap();
    private final ConcurrentHashMap<String, Disposable> draining = new ConcurrentHashMap();
    private final Scheduler drainScheduler;
    private final Duration drainTimeout;
    private volatile @Nullable McpStatelessServerHandler handler;
    private volatile boolean closed;

    public AccountScopedMcpStatelessTransport(AccountScopedMcpSseHub hub, McpJsonMapper mapper, Map<String, Object> capabilities, Map<String, Function<Map<String, Object>, Mono<Map<String, Object>>>> extensions) {
        this(hub, mapper, capabilities, extensions, new McpSchema.Implementation("burp-desktop", VERSION), connection -> {});
    }

    public AccountScopedMcpStatelessTransport(AccountScopedMcpSseHub hub, McpJsonMapper mapper, Map<String, Object> capabilities, Map<String, Function<Map<String, Object>, Mono<Map<String, Object>>>> extensions, McpSchema.Implementation serverInfo, Consumer<String> connectionReplacedListener) {
        this(hub, mapper, capabilities, extensions, serverInfo, connectionReplacedListener, Schedulers.parallel(), Duration.ofSeconds(30L));
    }

    AccountScopedMcpStatelessTransport(AccountScopedMcpSseHub hub, McpJsonMapper mapper, Map<String, Object> capabilities, Map<String, Function<Map<String, Object>, Mono<Map<String, Object>>>> extensions, McpSchema.Implementation serverInfo, Consumer<String> connectionReplacedListener, Scheduler drainScheduler, Duration drainTimeout) {
        this.hub = hub;
        this.serverInfo = serverInfo;
        this.connectionReplacedListener = connectionReplacedListener;
        this.mapper = mapper;
        this.capabilities = Map.copyOf(capabilities);
        this.extensions = Map.copyOf(extensions);
        this.drainScheduler = drainScheduler;
        this.drainTimeout = drainTimeout;
    }

    public void register() {
        this.hub.setMessageHandler(this);
    }

    @Override
    public void setMcpHandler(McpStatelessServerHandler handler) {
        this.handler = handler;
    }

    @Override
    public List<String> protocolVersions() {
        return List.of(VERSION);
    }

    @Override
    public void onMessage(String session, McpSchema.JSONRPCMessage message) {
        String connection = this.hub.mcpConnectionId();
        if (connection != null) {
            this.onMessage(connection, session, message);
        }
    }

    @Override
    public synchronized void onMessage(String connection, String session, McpSchema.JSONRPCMessage message) {
        McpSchema.JSONRPCNotification notification;
        if (this.closed) {
            return;
        }
        if (message instanceof McpSchema.JSONRPCRequest) {
            McpSchema.JSONRPCRequest request = (McpSchema.JSONRPCRequest)message;
            if (this.draining.containsKey(connection)) {
                return;
            }
            Map<String, Object> params = this.parameters(request.params());
            this.dispatch(connection, session, request, params);
            return;
        }
        if (message instanceof McpSchema.JSONRPCNotification && "notifications/cancelled".equals((notification = (McpSchema.JSONRPCNotification)message).method())) {
            ActiveCall call;
            String value;
            String requestConnection;
            Map<String, Object> params = this.parameters(notification.params());
            Object id = params.get("requestId");
            Object origin = this.parameters(params.get("_meta")).get("hakawai.mcp_connection_id");
            String string = requestConnection = origin instanceof String ? (value = (String)origin) : connection;
            if (!requestConnection.equals(connection) && !this.draining.containsKey(requestConnection)) {
                return;
            }
            if (id != null && (call = this.calls.remove(new Call(requestConnection, session, id))) != null) {
                call.dispose();
                return;
            }
        }
    }

    private void dispatch(String connection, String session, McpSchema.JSONRPCRequest request, Map<String, Object> params) {
        ActiveCall active;
        Call key = new Call(connection, session, request.id());
        if (this.calls.putIfAbsent(key, active = new ActiveCall()) != null) {
            return;
        }
        Function<McpSchema.ProgressNotification, Mono> progress = value -> Mono.defer(() -> this.draining.containsKey(connection) ? Mono.empty() : this.hub.sendPinnedForSession(connection, session, new McpSchema.JSONRPCNotification("2.0", "notifications/progress", value)).onErrorResume(error -> this.draining.containsKey(connection) ? Mono.empty() : Mono.error(error)));
        active.update(this.hub.prepareRequestSession(connection, session, request.method()).then(Mono.defer(() -> active.beginExecution() ? this.handle(request, params, progress) : Mono.empty()).onErrorResume(IllegalArgumentException.class, error -> Mono.just(AccountScopedMcpStatelessTransport.error(request, -32602, "Invalid parameters", null))).onErrorResume(error -> Mono.just(AccountScopedMcpStatelessTransport.error(request, -32603, "Internal error", null)))).onErrorResume(failure -> {
            log.warn("MCP 2026-07-28 session claim failed", (Throwable)failure);
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32603, "Session claim failed", null));
        }).flatMap(response -> this.hub.sendPinnedForSession(connection, session, (McpSchema.JSONRPCMessage)response)).contextWrite(ctx -> McpRequestContext.withSessionId(ctx, session)).subscribeOn(Schedulers.boundedElastic()).doFinally(signal -> this.calls.remove(key, active)).subscribe(ignored -> {}, error -> log.warn("MCP 2026-07-28 request delivery failed", (Throwable)error)));
    }

    private Mono<McpSchema.JSONRPCResponse> handle(McpSchema.JSONRPCRequest request, Map<String, Object> params, Function<McpSchema.ProgressNotification, Mono<Void>> progress) {
        String uri;
        Object object;
        Map<String, Object> meta = this.parameters(params.get("_meta"));
        Object version = meta.get("io.modelcontextprotocol/protocolVersion");
        if (!(version instanceof String)) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32602, "Missing protocol version", null));
        }
        if (!VERSION.equals(version)) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32022, "Unsupported protocol version", Map.of("supported", List.of(VERSION), "requested", version)));
        }
        if (!(meta.get("io.modelcontextprotocol/clientCapabilities") instanceof Map)) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32602, "Missing client capabilities", null));
        }
        if ("tools/call".equals(request.method()) && params.containsKey("arguments") && !(params.get("arguments") instanceof Map)) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32602, "Tool arguments must be an object", null));
        }
        Mono<McpSchema.JSONRPCResponse> response = "server/discover".equals(request.method()) ? Mono.just(new McpSchema.JSONRPCResponse("2.0", request.id(), Map.of("supportedVersions", List.of(VERSION), "capabilities", this.capabilities, "_meta", Map.of("io.modelcontextprotocol/serverInfo", Map.of("name", this.serverInfo.name(), "version", this.serverInfo.version()))), null)) : (this.extensions.containsKey(request.method()) && (!"resources/read".equals(request.method()) || (object = params.get("uri")) instanceof String && (uri = (String)object).startsWith("skill://")) ? Mono.defer(() -> this.extensions.get(request.method()).apply(params)).map(result -> new McpSchema.JSONRPCResponse("2.0", request.id(), result, null)).switchIfEmpty(Mono.defer(() -> this.sdkRequest(request, progress))) : this.sdkRequest(request, progress));
        return response.map(value -> this.protocolResult(request, (McpSchema.JSONRPCResponse)value)).switchIfEmpty(Mono.fromSupplier(() -> AccountScopedMcpStatelessTransport.error(request, -32603, "Empty handler response", null))).onErrorResume(McpError.class, e -> Mono.just(new McpSchema.JSONRPCResponse("2.0", request.id(), null, e.getJsonRpcError()))).onErrorResume(IllegalArgumentException.class, e -> Mono.just(AccountScopedMcpStatelessTransport.error(request, -32602, "Invalid parameters", null))).onErrorResume(e -> {
            log.warn("MCP 2026-07-28 handler failed", (Throwable)e);
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32603, "Internal error", null));
        });
    }

    private Mono<McpSchema.JSONRPCResponse> sdkRequest(McpSchema.JSONRPCRequest request, Function<McpSchema.ProgressNotification, Mono<Void>> progress) {
        if (!METHODS.contains(request.method())) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32601, "Method not found", null));
        }
        McpStatelessServerHandler current = this.handler;
        if (current == null) {
            return Mono.just(AccountScopedMcpStatelessTransport.error(request, -32603, "Handler unavailable", null));
        }
        return current.handleRequest(McpTransportContext.create(Map.of(PROGRESS, progress)), request);
    }

    private McpSchema.JSONRPCResponse protocolResult(McpSchema.JSONRPCRequest request, McpSchema.JSONRPCResponse response) {
        if (response.error() != null) {
            if (response.error().code() == -32002) {
                Map<String, String> map2;
                Object object = response.id();
                Integer n = -32602;
                Object object2 = this.parameters(request.params()).get("uri");
                if (object2 instanceof String) {
                    String uri = (String)object2;
                    map2 = Map.of("uri", uri);
                } else {
                    map2 = null;
                }
                return new McpSchema.JSONRPCResponse("2.0", object, null, new McpSchema.JSONRPCResponse.JSONRPCError(n, "Resource not found", map2));
            }
            return response;
        }
        LinkedHashMap<String, Object> result = new LinkedHashMap<String, Object>(this.parameters(response.result()));
        result.putIfAbsent("resultType", "complete");
        if ("complete".equals(result.get("resultType")) && !"tools/call".equals(request.method())) {
            result.put("ttlMs", 0);
            result.put("cacheScope", "private");
        }
        return new McpSchema.JSONRPCResponse("2.0", response.id(), result, null);
    }

    private Map<String, Object> parameters(@Nullable Object value) {
        return value == null || value instanceof String || value instanceof Boolean || value instanceof Number || value instanceof List ? Map.of() : this.mapper.convertValue(value, new TypeRef<Map<String, Object>>(this){});
    }

    private static McpSchema.JSONRPCResponse error(McpSchema.JSONRPCRequest request, int code, String message, @Nullable Object data) {
        return new McpSchema.JSONRPCResponse("2.0", request.id(), null, new McpSchema.JSONRPCResponse.JSONRPCError(code, message, data));
    }

    @Override
    public synchronized void onConnectionReset(String connection) {
        this.calls.forEach((key, call) -> {
            if (!key.connection().equals(connection) && !this.draining.containsKey(key.connection()) && this.calls.remove(key, call)) {
                call.dispose();
            }
        });
    }

    @Override
    public synchronized void onConnectionDraining(String connection) {
        if (this.closed) {
            return;
        }
        this.draining.computeIfAbsent(connection, key -> this.drainScheduler.schedule(() -> {
            this.cancelGeneration((String)key);
            this.draining.remove(key);
        }, this.drainTimeout.toNanos(), TimeUnit.NANOSECONDS));
        this.calls.forEach((key, call) -> {
            if (key.connection().equals(connection) && call.cancelBeforeExecution()) {
                this.calls.remove(key, call);
            }
        });
    }

    private void cancelGeneration(String connection) {
        this.calls.forEach((key, call) -> {
            if (key.connection().equals(connection) && this.calls.remove(key, call)) {
                call.dispose();
            }
        });
    }

    private void cancelAllCalls() {
        this.draining.values().forEach(Disposable::dispose);
        this.draining.clear();
        this.calls.values().forEach(ActiveCall::dispose);
        this.calls.clear();
    }

    @Override
    public synchronized void onConnectionReplaced(String connection) {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.cancelAllCalls();
        try {
            this.connectionReplacedListener.accept(connection);
        }
        catch (RuntimeException error) {
            log.warn("Connection replacement listener failed", error);
        }
    }

    @Override
    public synchronized Mono<Void> closeGracefully() {
        this.closed = true;
        this.cancelAllCalls();
        return Mono.empty();
    }

    private record Call(String connection, String session, Object id) {
    }

    private static final class ActiveCall {
        private final Disposable.Swap subscription = Disposables.swap();
        private boolean executing;

        private ActiveCall() {
        }

        synchronized boolean beginExecution() {
            if (this.subscription.isDisposed()) {
                return false;
            }
            this.executing = true;
            return true;
        }

        synchronized boolean cancelBeforeExecution() {
            if (this.executing) {
                return false;
            }
            this.subscription.dispose();
            return true;
        }

        void update(Disposable disposable) {
            this.subscription.update(disposable);
        }

        void dispose() {
            this.subscription.dispose();
        }
    }
}

