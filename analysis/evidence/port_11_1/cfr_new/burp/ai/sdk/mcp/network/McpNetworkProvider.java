/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.network;

import burp.ai.sdk.burpai.sse.SseLineBuffer;
import burp.ai.sdk.mcp.network.PostResponse;
import burp.ai.sdk.mcp.network.SseConnection;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;
import reactor.core.publisher.Mono;

public interface McpNetworkProvider {
    public Mono<SseConnection> openSseStream(String var1, Supplier<Map<String, String>> var2, Consumer<String> var3);

    default public Mono<SseConnection> openCandidateSseStream(String url, Supplier<Map<String, String>> headers, Consumer<String> chunkHandler) {
        return Mono.error(new UnsupportedOperationException("Connection handover is unsupported"));
    }

    default public Mono<PostResponse> sendHandoverReadiness(String url, String body, Map<String, String> headers) {
        return Mono.error(new UnsupportedOperationException("Connection handover is unsupported"));
    }

    default public Mono<PostResponse> sendHandoverActivation(String url, String body, Map<String, String> headers) {
        return Mono.error(new UnsupportedOperationException("Connection handover is unsupported"));
    }

    public Mono<PostResponse> sendPost(String var1, String var2, Map<String, String> var3);

    public SseLineBuffer.Mode sseDeliveryMode();

    public boolean isClosed();

    public Mono<Void> close();
}

