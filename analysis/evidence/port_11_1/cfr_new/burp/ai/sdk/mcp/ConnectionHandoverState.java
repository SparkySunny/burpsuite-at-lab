/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import org.jspecify.annotations.Nullable;

public sealed interface ConnectionHandoverState {

    public record Closed() implements ConnectionHandoverState
    {
    }

    public record Draining(String activeConnectionId, String drainingConnectionId) implements ConnectionHandoverState
    {
    }

    public record Preparing(String activeConnectionId, String candidateConnectionId) implements ConnectionHandoverState
    {
    }

    public record Active(String connectionId) implements ConnectionHandoverState
    {
    }

    public record LegacyConnected(String connectionId) implements ConnectionHandoverState
    {
    }

    public record Verifying(String connectionId) implements ConnectionHandoverState
    {
    }

    public record Reclaiming(String connectionId, int remainingSessions) implements ConnectionHandoverState
    {
    }

    public record Accepted(String connectionId) implements ConnectionHandoverState
    {
    }

    public record Connecting(@Nullable String previousConnectionId) implements ConnectionHandoverState
    {
    }
}

