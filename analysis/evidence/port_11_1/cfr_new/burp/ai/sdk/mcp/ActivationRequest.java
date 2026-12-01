/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Set;
import java.util.UUID;

public record ActivationRequest(@JsonProperty(value="activation_id") UUID activationId, @JsonProperty(value="expected_active_connection_id") String expectedActiveConnectionId, @JsonProperty(value="mcp_session_ids") Set<String> mcpSessionIds) {
}

