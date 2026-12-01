/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.common.json;

import java.util.Map;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public final class JsonUtils {
    private JsonUtils() {
    }

    public static Optional<Map<String, Object>> asStringObjectMap(@Nullable Object obj) {
        if (obj instanceof Map) {
            return Optional.of((Map)obj);
        }
        return Optional.empty();
    }

    public static Optional<Map<String, Object>> getNestedMap(Map<String, Object> parent, String key) {
        Object value = parent.get(key);
        if (value instanceof Map) {
            return Optional.of((Map)value);
        }
        return Optional.empty();
    }
}

