/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.burpai.spec;

import burp.ai.sdk.burpai.spec.dto.BurpAISchema;
import org.jspecify.annotations.Nullable;

public final class Methods {
    public static final String INITIALIZE = "initialize";
    public static final String PING = "ping";
    public static final String MESSAGE = "message";
    public static final String NOTIFICATIONS_INITIALIZED = "notifications/initialized";
    public static final String SESSION_READY = "session/ready";
    public static final String MESSAGE_SUFFIX = "/message";
    public static final String SIGNAL_PREFIX = "signal/";
    public static final String SIGNAL_CANCEL = "signal/cancel";
    public static final String SIGNAL_PAUSE = "signal/pause";
    public static final String SIGNAL_RESUME = "signal/resume";

    public static boolean isStreaming(@Nullable String method) {
        return method != null && (method.equals(MESSAGE) || method.endsWith(MESSAGE_SUFFIX)) && !Methods.isSignal(method);
    }

    public static boolean isSignal(@Nullable String method) {
        return method != null && method.startsWith(SIGNAL_PREFIX);
    }

    public static @Nullable String extractMethod(BurpAISchema.JSONRPCMessage message) {
        if (message instanceof BurpAISchema.JSONRPCRequest) {
            BurpAISchema.JSONRPCRequest request = (BurpAISchema.JSONRPCRequest)message;
            return request.method();
        }
        if (message instanceof BurpAISchema.JSONRPCNotification) {
            BurpAISchema.JSONRPCNotification notification = (BurpAISchema.JSONRPCNotification)message;
            return notification.method();
        }
        return null;
    }

    private Methods() {
    }
}

