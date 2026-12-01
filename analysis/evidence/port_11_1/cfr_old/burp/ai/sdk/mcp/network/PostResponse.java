/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp.network;

import java.util.Map;
import org.jspecify.annotations.Nullable;

public record PostResponse(int statusCode, @Nullable String body, Map<String, String> headers) {
}

