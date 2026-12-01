/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.network;

import reactor.core.publisher.Mono;

public interface SseConnection {
    public Mono<Void> close();

    default public Mono<TerminationReason> completion() {
        return Mono.never();
    }

    public static enum TerminationReason {
        EOF,
        READ_ERROR,
        DRAINING,
        REPLACED,
        LOCAL_CLOSE,
        APPLICATION_UNRESPONSIVE;

    }
}

