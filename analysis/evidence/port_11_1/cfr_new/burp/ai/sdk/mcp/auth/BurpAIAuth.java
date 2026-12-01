/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.auth;

import burp.ai.sdk.burpai.spec.BurpAIHttpHeaders;
import burp.ai.sdk.mcp.auth.RequestHeaderProvider;
import java.io.Closeable;
import java.lang.runtime.SwitchBootstraps;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BurpAIAuth
implements Closeable {
    private static final Logger logger = LoggerFactory.getLogger(BurpAIAuth.class);
    private final AuthMode mode;
    private final @Nullable Closeable lifecycle;

    private BurpAIAuth(AuthMode mode, @Nullable Closeable lifecycle) {
        this.mode = mode;
        this.lifecycle = lifecycle;
    }

    BurpAIAuth(@Nullable Closeable lifecycle) {
        this(new BearerMode(() -> "", "lifecycle-test-token"), lifecycle);
    }

    public static BurpAIAuth forwardAuth(String activationToken) {
        return new BurpAIAuth(new ForwardAuthMode(activationToken), null);
    }

    public static BurpAIAuth bearer(Supplier<String> tokenSupplier, String activationToken) {
        return new BurpAIAuth(new BearerMode(tokenSupplier, activationToken), null);
    }

    public RequestHeaderProvider headerProvider() {
        AuthMode authMode = this.mode;
        Objects.requireNonNull(authMode);
        AuthMode authMode2 = authMode;
        int n = 0;
        return switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{BearerMode.class, ForwardAuthMode.class}, (Object)authMode2, n)) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                BearerMode b = (BearerMode)authMode2;
                yield (method, path, rpcMethod) -> {
                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("Portswigger-Burp-Ai-Token", b.activationToken());
                    String token = b.tokenSupplier().get();
                    if (token != null && !token.isBlank()) {
                        headers.putAll(RequestHeaderProvider.bearer(() -> token).getHeaders(method, path, rpcMethod));
                    }
                    return Map.copyOf(headers);
                };
            }
            case 1 -> {
                ForwardAuthMode f = (ForwardAuthMode)authMode2;
                yield (method, path, rpcMethod) -> Map.of("Portswigger-Burp-Ai-Token", f.activationToken());
            }
        };
    }

    public Supplier<Map<String, String>> mcpHeaderSupplier() {
        RequestHeaderProvider provider = this.headerProvider();
        return () -> new HashMap<String, String>(provider.getHeaders("GET", "/api/v1/mcp", null));
    }

    @Override
    public void close() {
        if (this.lifecycle != null) {
            try {
                this.lifecycle.close();
            }
            catch (Exception e) {
                logger.warn("Error closing auth lifecycle", e);
            }
        }
    }

    static sealed interface AuthMode
    permits BearerMode, ForwardAuthMode {
    }

    record BearerMode(Supplier<String> tokenSupplier, String activationToken) implements AuthMode
    {
        BearerMode {
            Objects.requireNonNull(tokenSupplier, "tokenSupplier");
            Objects.requireNonNull(activationToken, "activationToken");
            if (activationToken.isBlank()) {
                throw new IllegalArgumentException("activationToken must not be blank");
            }
            if (BurpAIHttpHeaders.containsHeaderUnsafeChar(activationToken)) {
                throw new IllegalArgumentException("activationToken contains an HTTP-control character (CR/LF, NUL, or other RFC 9110-prohibited byte) \u2014 refusing to install a token that would split or smuggle outbound HTTP headers");
            }
        }
    }

    record ForwardAuthMode(String activationToken) implements AuthMode
    {
        ForwardAuthMode {
            Objects.requireNonNull(activationToken, "activationToken");
            if (activationToken.isBlank()) {
                throw new IllegalArgumentException("activationToken must not be blank");
            }
            if (BurpAIHttpHeaders.containsHeaderUnsafeChar(activationToken)) {
                throw new IllegalArgumentException("activationToken contains an HTTP-control character (CR/LF, NUL, or other RFC 9110-prohibited byte) \u2014 refusing to install a token that would split or smuggle outbound HTTP headers");
            }
        }
    }
}

