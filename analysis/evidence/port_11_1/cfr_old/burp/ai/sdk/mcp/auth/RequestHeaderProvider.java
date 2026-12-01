/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.auth;

import burp.ai.sdk.burpai.spec.BurpAIHttpHeaders;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import reactor.util.context.ContextView;

@FunctionalInterface
public interface RequestHeaderProvider {
    public static final RequestHeaderProvider NOOP = (method, path, rpcMethod) -> Map.of();

    public static RequestHeaderProvider bearer(Supplier<String> jwtSupplier) {
        Objects.requireNonNull(jwtSupplier, "jwtSupplier");
        return (method, path, rpcMethod) -> {
            String jwt = (String)jwtSupplier.get();
            Objects.requireNonNull(jwt, "jwtSupplier returned null");
            if (jwt.isBlank()) {
                throw new IllegalStateException("jwtSupplier returned blank token");
            }
            if (BurpAIHttpHeaders.containsHeaderUnsafeChar(jwt)) {
                throw new IllegalStateException("jwtSupplier returned a token containing HTTP-control characters (CR/LF, NUL, or other RFC 9110-prohibited byte)");
            }
            return Map.of("Authorization", BurpAIHttpHeaders.bearerToken(jwt));
        };
    }

    public Map<String, String> getHeaders(String var1, String var2, @Nullable String var3);

    default public Map<String, String> getHeaders(String method, String path, @Nullable String rpcMethod, ContextView context) {
        return this.getHeaders(method, path, rpcMethod);
    }
}

