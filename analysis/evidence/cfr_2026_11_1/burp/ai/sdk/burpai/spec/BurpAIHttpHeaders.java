/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.burpai.spec;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import org.jspecify.annotations.Nullable;

public final class BurpAIHttpHeaders {
    public static final String LAST_EVENT_ID = "Last-Event-ID";
    public static final String PROTOCOL_VERSION = "BurpAI-Protocol-Version";
    public static final String MCP_SESSION_ID = "MCP-Session-Id";
    public static final String MCP_CONNECTION_ID = "X-MCP-Connection-Id";
    public static final String MCP_CAPABILITIES = "X-MCP-Capabilities";
    public static final String MCP_CONNECTION_MODE = "X-MCP-Connection-Mode";
    public static final String MCP_PROTOCOL_VERSION = "MCP-Protocol-Version";
    public static final String AUTHORIZATION = "Authorization";
    public static final String ACTIVATION_TOKEN = "Portswigger-Burp-Ai-Token";
    public static final String ACCEPT = "Accept";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CONTENT_LENGTH = "Content-Length";
    public static final String CACHE_CONTROL = "Cache-Control";
    public static final String SESSION_TOKEN = "Burpai-Session-Token";
    public static final String CLIENT_SESSION_ID = "Portswigger-Client-Session-Id";
    public static final String ENGAGEMENT_ID = "Burpai-Engagement-Id";
    private static final Set<String> RESERVED = BurpAIHttpHeaders.buildReservedSet();
    private static final Pattern UNSAFE_HEADER_CHARS_PATTERN = Pattern.compile("[\\x00-\\x08\\x0A-\\x1F\\x7F]");

    private BurpAIHttpHeaders() {
    }

    public static String bearerToken(String token) {
        Objects.requireNonNull(token, "token");
        if (token.isBlank()) {
            throw new IllegalArgumentException("token must not be blank");
        }
        return "Bearer " + token;
    }

    private static Set<String> buildReservedSet() {
        TreeSet<String> reserved = new TreeSet<String>(String.CASE_INSENSITIVE_ORDER);
        reserved.add(AUTHORIZATION);
        reserved.add(ACTIVATION_TOKEN);
        reserved.add(SESSION_TOKEN);
        reserved.add(PROTOCOL_VERSION);
        reserved.add(LAST_EVENT_ID);
        reserved.add(ACCEPT);
        reserved.add(CONTENT_TYPE);
        reserved.add(CONTENT_LENGTH);
        reserved.add(CACHE_CONTROL);
        reserved.add(MCP_SESSION_ID);
        reserved.add(MCP_CONNECTION_ID);
        reserved.add(MCP_CAPABILITIES);
        reserved.add(MCP_CONNECTION_MODE);
        reserved.add(MCP_PROTOCOL_VERSION);
        return Collections.unmodifiableSet(reserved);
    }

    public static boolean isReserved(String name) {
        Objects.requireNonNull(name, "name");
        return RESERVED.contains(name.strip());
    }

    public static boolean containsHeaderUnsafeChar(@Nullable String value) {
        if (value == null) {
            return false;
        }
        for (int i = 0; i < value.length(); ++i) {
            char c = value.charAt(i);
            if ((c >= ' ' || c == '\t') && c != '\u007f') continue;
            return true;
        }
        return false;
    }

    public static String sanitizeForMessage(String value) {
        Objects.requireNonNull(value, "value");
        return UNSAFE_HEADER_CHARS_PATTERN.matcher(value).replaceAll("_");
    }
}

