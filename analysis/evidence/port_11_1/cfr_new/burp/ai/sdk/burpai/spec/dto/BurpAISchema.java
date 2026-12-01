/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.burpai.spec.dto;

import burp.ai.sdk.common.json.JsonUtils;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude$Include;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;
import org.jspecify.annotations.Nullable;

public class BurpAISchema {
    public static final String BURPAI_PROTOCOL_VERSION = "2025-11-05";
    public static final String JSONRPC_VERSION = "2.0";
    public static final String SESSION_ID_PATTERN = "^[a-zA-Z0-9_-]{1,128}$";
    private static final Pattern COMPILED_SESSION_ID_PATTERN = Pattern.compile("^[a-zA-Z0-9_-]{1,128}$");

    private BurpAISchema() {
    }

    public static Optional<String> extractSessionId(@Nullable Object paramsOrResult) {
        return JsonUtils.asStringObjectMap(paramsOrResult).map(map2 -> map2.get("burpai_session_id")).filter(String.class::isInstance).map(String.class::cast);
    }

    public static void validateSessionIdFormat(String sessionId) {
        if (!COMPILED_SESSION_ID_PATTERN.matcher(sessionId).matches()) {
            throw new IllegalArgumentException("session ID has invalid format (must be 1-128 alphanumeric characters, hyphens, or underscores): " + sessionId);
        }
    }

    public static void validateOptionalSessionId(@Nullable String sessionId) {
        if (sessionId != null) {
            BurpAISchema.validateSessionIdFormat(sessionId);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record InitializeResult(@JsonProperty(value="protocol_version") String protocolVersion, @JsonProperty(value="capabilities") @Nullable ServerCapabilities capabilities, @JsonProperty(value="server_info") Implementation serverInfo, @JsonProperty(value="instructions") @Nullable String instructions, @JsonProperty(value="burpai_session_id") @Nullable String burpaiSessionId, @JsonProperty(value="session_token") @Nullable String sessionToken, @JsonProperty(value="account_id") @Nullable String accountId) {
        public InitializeResult(String protocolVersion, ServerCapabilities capabilities, Implementation serverInfo) {
            this(protocolVersion, capabilities, serverInfo, null, null, null, null);
        }

        public InitializeResult(String protocolVersion, ServerCapabilities capabilities, Implementation serverInfo, @Nullable String instructions) {
            this(protocolVersion, capabilities, serverInfo, instructions, null, null, null);
        }

        public InitializeResult(String protocolVersion, ServerCapabilities capabilities, Implementation serverInfo, @Nullable String instructions, @Nullable String burpaiSessionId) {
            this(protocolVersion, capabilities, serverInfo, instructions, burpaiSessionId, null, null);
        }

        public InitializeResult(String protocolVersion, @Nullable ServerCapabilities capabilities, Implementation serverInfo, @Nullable String instructions, @Nullable String burpaiSessionId, @Nullable String sessionToken) {
            this(protocolVersion, capabilities, serverInfo, instructions, burpaiSessionId, sessionToken, null);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record InitializeRequest(@JsonProperty(value="protocol_version") String protocolVersion, @JsonProperty(value="capabilities") @Nullable ClientCapabilities capabilities, @JsonProperty(value="client_info") @Nullable Implementation clientInfo, @JsonProperty(value="burpai_session_id") @Nullable String burpaiSessionId) {
        public InitializeRequest(String protocolVersion, Implementation clientInfo) {
            this(protocolVersion, new ClientCapabilities(), clientInfo, null);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record ServerCapabilities(@JsonProperty(value="streaming") @Nullable Boolean streaming, @JsonProperty(value="cancel") @Nullable Boolean cancel) {
        public ServerCapabilities() {
            this(null, null);
        }

        public boolean supportsCancel() {
            return Boolean.TRUE.equals(this.cancel);
        }

        public boolean supportsStreaming() {
            return this.streaming == null || this.streaming != false;
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record ClientCapabilities(@JsonProperty(value="cancel") @Nullable Boolean cancel) {
        public ClientCapabilities() {
            this(null);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record Implementation(@JsonProperty(value="name") String name, @JsonProperty(value="version") String version) {
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record JSONRPCResponse(@JsonProperty(value="jsonrpc") String jsonrpc, @JsonProperty(value="id") Object id, @JsonProperty(value="result") @Nullable Object result, @JsonProperty(value="error") @Nullable JSONRPCError error) implements JSONRPCMessage
    {
        public JSONRPCResponse(Object id, Object result) {
            this(BurpAISchema.JSONRPC_VERSION, id, result, null);
        }

        public JSONRPCResponse(Object id, JSONRPCError error) {
            this(BurpAISchema.JSONRPC_VERSION, id, null, error);
        }

        @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
        @JsonIgnoreProperties(ignoreUnknown=true)
        public record JSONRPCError(@JsonProperty(value="code") int code, @JsonProperty(value="message") @Nullable String message, @JsonProperty(value="data") @Nullable Object data) {
            public JSONRPCError(int code, @Nullable String message) {
                this(code, message, null);
            }
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record JSONRPCNotification(@JsonProperty(value="jsonrpc") String jsonrpc, @JsonProperty(value="method") String method, @JsonProperty(value="params") @Nullable Object params) implements JSONRPCMessage
    {
        public JSONRPCNotification(String method, @Nullable Object params) {
            this(BurpAISchema.JSONRPC_VERSION, method, params);
        }
    }

    @JsonInclude(value=JsonInclude.Include.NON_ABSENT)
    @JsonIgnoreProperties(ignoreUnknown=true)
    public record JSONRPCRequest(@JsonProperty(value="jsonrpc") String jsonrpc, @JsonProperty(value="method") String method, @JsonProperty(value="id") Object id, @JsonProperty(value="params") @Nullable Object params) implements JSONRPCMessage
    {
        public JSONRPCRequest(String method, Object id, @Nullable Object params) {
            this(BurpAISchema.JSONRPC_VERSION, method, id, params);
        }
    }

    public static sealed interface JSONRPCMessage
    permits JSONRPCRequest, JSONRPCNotification, JSONRPCResponse {
        public String jsonrpc();
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    public record UsageMetrics(@JsonProperty(value="input_tokens") @Nullable Integer inputTokens, @JsonProperty(value="output_tokens") @Nullable Integer outputTokens) {
    }

    public record ToolCall(@Nullable String name, @Nullable Map<String, Object> input, @Nullable String toolUseId, @Nullable Object resultContent) {
        public @Nullable String resultContentString() {
            String s;
            Object object = this.resultContent;
            return object instanceof String ? (s = (String)object) : null;
        }

        static @Nullable ToolCall fromMap(@Nullable Map<String, Object> map2) {
            String s;
            Map<String, Object> map3;
            String s2;
            if (map2 == null) {
                return null;
            }
            Object nameObj = map2.get("name");
            String name = nameObj instanceof String ? (s2 = (String)nameObj) : null;
            Object inputObj = map2.get("input");
            if (inputObj instanceof Map) {
                Map m = (Map)inputObj;
                map3 = Map.copyOf(m);
            } else {
                map3 = null;
            }
            Map<String, Object> input = map3;
            Object toolUseIdObj = map2.get("tool_use_id");
            String toolUseId = toolUseIdObj instanceof String ? (s = (String)toolUseIdObj) : null;
            Object resultContent = map2.get("content");
            return new ToolCall(name, input, toolUseId, resultContent);
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    public record ContentBlock(@JsonProperty(value="type") String type, @JsonProperty(value="text") @Nullable String text, @JsonProperty(value="tool") @Nullable Map<String, Object> tool) {
        public ContentBlock(@JsonProperty(value="type") String type, @JsonProperty(value="text") @Nullable String text, @JsonProperty(value="tool") @Nullable Map<String, Object> tool) {
            Objects.requireNonNull(type, "type must not be null");
            if (tool != null) {
                tool = Map.copyOf(tool);
            }
        }

        public ContentBlockType blockType() {
            return ContentBlockType.fromWire(this.type);
        }

        public @Nullable ToolCall toolCall() {
            return ToolCall.fromMap(this.tool);
        }

        public @Nullable String toolName() {
            ToolCall tc = this.toolCall();
            return tc != null ? tc.name() : null;
        }

        public @Nullable Map<String, Object> toolArgs() {
            ToolCall tc = this.toolCall();
            return tc != null ? tc.input() : null;
        }

        public @Nullable String toolResult() {
            ToolCall tc = this.toolCall();
            return tc != null ? tc.resultContentString() : null;
        }
    }

    public static enum ContentBlockType {
        TEXT("text"),
        TOOL_USE("tool_use"),
        TOOL_RESULT("tool_result"),
        UNKNOWN(null);

        private final @Nullable String wireValue;

        private ContentBlockType(String wireValue) {
            this.wireValue = wireValue;
        }

        public @Nullable String wireValue() {
            return this.wireValue;
        }

        public static ContentBlockType fromWire(@Nullable String value) {
            if (value == null) {
                return UNKNOWN;
            }
            for (ContentBlockType blockType : ContentBlockType.values()) {
                if (!value.equals(blockType.wireValue)) continue;
                return blockType;
            }
            return UNKNOWN;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    public record MessageObject(@JsonProperty(value="role") @Nullable String role, @JsonProperty(value="content") @Nullable List<ContentBlock> content) {
        public MessageRole messageRole() {
            return MessageRole.fromWire(this.role);
        }
    }

    public static enum MessageRole {
        ASSISTANT("assistant"),
        UNKNOWN(null);

        private final @Nullable String wireValue;

        private MessageRole(String wireValue) {
            this.wireValue = wireValue;
        }

        public @Nullable String wireValue() {
            return this.wireValue;
        }

        public static MessageRole fromWire(@Nullable String value) {
            if (value == null) {
                return UNKNOWN;
            }
            for (MessageRole role : MessageRole.values()) {
                if (!value.equals(role.wireValue)) continue;
                return role;
            }
            return UNKNOWN;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @JsonInclude(value=JsonInclude.Include.NON_NULL)
    public record MessageChunk(@JsonProperty(value="type") MessageChunkType type, @JsonProperty(value="message") @Nullable MessageObject message, @JsonProperty(value="usage") @Nullable UsageMetrics usage, @JsonProperty(value="cancelled") @Nullable Boolean cancelled) {
        public static MessageChunk text(String text) {
            ContentBlock block = new ContentBlock("text", text, null);
            MessageObject message = new MessageObject("assistant", List.of(block));
            return new MessageChunk(MessageChunkType.MESSAGE_CHUNK, message, null, null);
        }

        public static MessageChunk complete(String text) {
            ContentBlock block = new ContentBlock("text", text, null);
            MessageObject message = new MessageObject("assistant", List.of(block));
            return new MessageChunk(MessageChunkType.MESSAGE_COMPLETE, message, null, null);
        }

        public boolean isDone() {
            return this.type == MessageChunkType.MESSAGE_COMPLETE;
        }

        public List<ContentBlock> contentBlocks() {
            if (this.message == null || this.message.content() == null) {
                return List.of();
            }
            return this.message.content();
        }

        public String textContent() {
            StringBuilder sb = new StringBuilder();
            for (ContentBlock block : this.contentBlocks()) {
                if (block.blockType() != ContentBlockType.TEXT || block.text() == null) continue;
                sb.append(block.text());
            }
            return sb.toString();
        }
    }

    public static enum MessageChunkType {
        MESSAGE_CHUNK,
        MESSAGE_COMPLETE;

    }
}

