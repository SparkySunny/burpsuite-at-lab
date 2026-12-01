/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import java.time.Duration;
import java.util.Objects;
import org.jspecify.annotations.Nullable;

public record HandoverLifecycleEvent(Phase phase, Outcome outcome, Reason reason, Duration elapsed, @Nullable String correlationId) {
    static final int MAX_CORRELATION_ID_LENGTH = 128;

    public HandoverLifecycleEvent(Phase phase, Outcome outcome, Reason reason, Duration elapsed, @Nullable String correlationId) {
        Objects.requireNonNull(phase, "phase");
        Objects.requireNonNull(outcome, "outcome");
        Objects.requireNonNull(reason, "reason");
        Objects.requireNonNull(elapsed, "elapsed");
        if (elapsed.isNegative()) {
            throw new IllegalArgumentException("elapsed must not be negative");
        }
        if (correlationId != null) {
            if (correlationId.length() > 128) {
                throw new IllegalArgumentException("correlationId exceeds 128 characters");
            }
            if (correlationId.chars().anyMatch(Character::isISOControl)) {
                throw new IllegalArgumentException("correlationId must not contain control characters");
            }
        }
    }

    public static enum Phase {
        CANDIDATE,
        ACTIVATION,
        DRAIN,
        FALLBACK;

    }

    public static enum Outcome {
        ACCEPTED,
        ACTIVATED,
        ALREADY_ACTIVATED,
        COMPLETED,
        FAILED,
        INVALID,
        MISSING,
        REJECTED,
        READY,
        TIMEOUT;

    }

    public static enum Reason {
        NEGOTIATED,
        LEGACY,
        DISABLED,
        READY,
        UNSUPPORTED,
        APPLICATION_UNRESPONSIVE,
        GATEWAY_DRAINING,
        CLIENT_DISCONNECTED,
        INVALID_PAYLOAD,
        MISSING_PAYLOAD,
        UNKNOWN;

    }
}

