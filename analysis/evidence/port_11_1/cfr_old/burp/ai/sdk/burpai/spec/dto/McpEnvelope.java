/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.burpai.spec.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonRawValue;
import org.jspecify.annotations.Nullable;

public final class McpEnvelope {
    private McpEnvelope() {
    }

    public static final class AccountScoped {
        public static final String TYPE_CONNECTION_ACCEPTED = "connection.accepted";
        public static final String TYPE_CONNECTION_CLOSED = "connection.closed";
        public static final String TYPE_MCP_MESSAGE = "mcp.message";
        public static final String CLOSE_REASON_REPLACED = "replaced";

        private AccountScoped() {
        }

        public record RawMcpMessage(@JsonProperty(value="type") String type, @JsonProperty(value="mcp_connection_id") @Nullable String mcpConnectionId, @JsonProperty(value="mcp_session_id") String mcpSessionId, @JsonProperty(value="message") @JsonRawValue String message) {
        }

        public record McpMessage(@JsonProperty(value="type") String type, @JsonProperty(value="mcp_connection_id") @Nullable String mcpConnectionId, @JsonProperty(value="mcp_session_id") String mcpSessionId, @JsonProperty(value="message") Object message) {
        }

        public record ConnectionClosed(@JsonProperty(value="type") String type, @JsonProperty(value="mcp_connection_id") String mcpConnectionId, @JsonProperty(value="reason") String reason) {
        }

        public record ConnectionAccepted(@JsonProperty(value="type") String type, @JsonProperty(value="mcp_connection_id") String mcpConnectionId) {
        }
    }
}

