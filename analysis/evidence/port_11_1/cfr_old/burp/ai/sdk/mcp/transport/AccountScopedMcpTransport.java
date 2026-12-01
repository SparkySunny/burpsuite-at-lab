/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import burp.ai.sdk.mcp.transport.AccountScopedMcpSseHub;
import io.modelcontextprotocol.json.McpJsonMapper;
import io.modelcontextprotocol.json.TypeRef;
import io.modelcontextprotocol.spec.McpSchema;
import io.modelcontextprotocol.spec.McpStreamableServerTransport;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

public final class AccountScopedMcpTransport
implements McpStreamableServerTransport {
    private static final Logger log = LoggerFactory.getLogger(AccountScopedMcpTransport.class);
    private final String mcpSessionId;
    private final AccountScopedMcpSseHub hub;
    private final McpJsonMapper jsonMapper;
    private final AtomicBoolean closed = new AtomicBoolean(false);

    AccountScopedMcpTransport(String mcpSessionId, AccountScopedMcpSseHub hub, McpJsonMapper jsonMapper) {
        this.mcpSessionId = mcpSessionId;
        this.hub = hub;
        this.jsonMapper = jsonMapper;
    }

    @Override
    public Mono<Void> sendMessage(McpSchema.JSONRPCMessage message) {
        return this.sendMessage(message, null);
    }

    @Override
    public Mono<Void> sendMessage(McpSchema.JSONRPCMessage message, @Nullable String messageId) {
        if (this.closed.get()) {
            return Mono.error(new IllegalStateException("Transport closed; message dropped for session " + this.mcpSessionId));
        }
        return this.hub.sendForSession(this.mcpSessionId, message);
    }

    @Override
    public <T> T unmarshalFrom(Object data, TypeRef<T> typeRef) {
        return this.jsonMapper.convertValue(data, typeRef);
    }

    @Override
    public Mono<Void> closeGracefully() {
        this.closed.set(true);
        log.debug("Account-scoped transport closed for session {}", (Object)this.mcpSessionId);
        return Mono.empty();
    }

    @Override
    public void close() {
        this.closed.set(true);
    }

    public String mcpSessionId() {
        return this.mcpSessionId;
    }

    public boolean isClosed() {
        return this.closed.get();
    }
}

