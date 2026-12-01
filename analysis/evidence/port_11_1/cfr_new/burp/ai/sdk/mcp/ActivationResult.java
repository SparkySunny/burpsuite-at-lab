/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.UUID;
import org.jspecify.annotations.Nullable;

public record ActivationResult(@JsonProperty(value="activation_id") UUID activationId, @JsonProperty(value="active_connection_id") String activeConnectionId, @JsonProperty(value="draining_connection_id") @Nullable String drainingConnectionId, @JsonProperty(value="outcome") Outcome outcome) {

    public static enum Outcome {
        ACTIVATED,
        ALREADY_ACTIVATED;

    }
}

