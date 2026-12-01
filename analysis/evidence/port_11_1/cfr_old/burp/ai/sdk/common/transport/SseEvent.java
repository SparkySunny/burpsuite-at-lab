/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.common.transport;

import org.jspecify.annotations.Nullable;

public record SseEvent(@Nullable String id, @Nullable String event, String data) {
    @Override
    public String toString() {
        return "SseEvent{id='" + this.id + "', event='" + this.event + "', data='" + this.data + "'}";
    }
}

