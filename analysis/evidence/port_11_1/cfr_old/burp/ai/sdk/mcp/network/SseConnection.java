/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.network;

import reactor.core.publisher.Mono;

public interface SseConnection {
    public Mono<Void> close();
}

