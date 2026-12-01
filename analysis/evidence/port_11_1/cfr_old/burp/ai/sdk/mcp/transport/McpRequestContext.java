/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.transport;

import java.util.Optional;
import org.jspecify.annotations.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

public final class McpRequestContext {
    public static final String MCP_SESSION_ID_KEY = "burpai.mcp.session_id";

    private McpRequestContext() {
    }

    public static Context withSessionId(Context ctx, @Nullable String mcpSessionId) {
        if (mcpSessionId == null || mcpSessionId.isBlank()) {
            return ctx;
        }
        return ctx.put(MCP_SESSION_ID_KEY, mcpSessionId);
    }

    public static Optional<String> sessionId(ContextView ctx) {
        return ctx.getOrEmpty(MCP_SESSION_ID_KEY);
    }
}

