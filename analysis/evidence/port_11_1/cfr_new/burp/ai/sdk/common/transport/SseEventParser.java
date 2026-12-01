/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.common.transport;

import burp.ai.sdk.common.transport.SseEvent;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SseEventParser {
    private static final Logger logger = LoggerFactory.getLogger(SseEventParser.class);
    public static final long DEFAULT_MAX_EVENT_SIZE = 0x100000L;
    private final Consumer<SseEvent> eventConsumer;
    private final StringBuilder dataBuffer = new StringBuilder();
    private final long maxEventSize;
    private @Nullable String currentId;
    private @Nullable String currentEvent;
    private boolean skippingOversizedEvent;

    public SseEventParser(Consumer<SseEvent> eventConsumer) {
        this(eventConsumer, 0x100000L);
    }

    public SseEventParser(Consumer<SseEvent> eventConsumer, long maxEventSize) {
        if (maxEventSize <= 0L) {
            throw new IllegalArgumentException("maxEventSize must be positive");
        }
        this.eventConsumer = eventConsumer;
        this.maxEventSize = maxEventSize;
    }

    public void processLine(String line) {
        if (line == null) {
            return;
        }
        if (line.isEmpty()) {
            if (this.skippingOversizedEvent) {
                this.skippingOversizedEvent = false;
                this.dataBuffer.setLength(0);
                this.currentEvent = null;
            } else {
                this.completeEvent();
            }
            return;
        }
        if (this.skippingOversizedEvent) {
            return;
        }
        if (line.startsWith("id:")) {
            String idValue = SseEventParser.stripLeadingSpace(line.substring(3));
            this.currentId = idValue.isEmpty() ? null : idValue;
        } else if (line.startsWith("event:")) {
            this.currentEvent = SseEventParser.stripLeadingSpace(line.substring(6));
        } else if (line.startsWith("data:")) {
            if (!this.dataBuffer.isEmpty()) {
                this.dataBuffer.append('\n');
            }
            String dataLine = SseEventParser.stripLeadingSpace(line.substring(5));
            long newSize = this.dataBuffer.length() + dataLine.length();
            if (newSize > this.maxEventSize) {
                logger.warn("SSE event data exceeds maximum size of {} bytes (attempted size: {} bytes), skipping event", (Object)this.maxEventSize, (Object)newSize);
                this.skippingOversizedEvent = true;
                this.dataBuffer.setLength(0);
                this.currentEvent = null;
                return;
            }
            this.dataBuffer.append(dataLine);
        } else if (!line.startsWith(":")) {
            logger.debug("Unknown SSE line format: {}", (Object)line);
        }
    }

    private void completeEvent() {
        if (!this.dataBuffer.isEmpty()) {
            String data = this.dataBuffer.toString();
            SseEvent event = new SseEvent(this.currentId, this.currentEvent, data);
            logger.debug("Completed SSE event: {}", (Object)event);
            try {
                this.eventConsumer.accept(event);
            }
            catch (Exception e) {
                logger.error("Error processing SSE event: {}", (Object)e.getMessage(), (Object)e);
            }
        }
        this.dataBuffer.setLength(0);
        this.currentEvent = null;
    }

    private static String stripLeadingSpace(String value) {
        if (!value.isEmpty() && value.charAt(0) == ' ') {
            return value.substring(1);
        }
        return value;
    }

    public void reset() {
        this.dataBuffer.setLength(0);
        this.currentId = null;
        this.currentEvent = null;
        this.skippingOversizedEvent = false;
        logger.debug("SSE parser state reset");
    }
}

