/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.burpai.sse;

import java.util.function.Consumer;

public final class SseLineBuffer
implements Consumer<String> {
    private final StringBuilder buffer = new StringBuilder();
    private final Consumer<String> lineHandler;
    private final Mode mode;

    public SseLineBuffer(Consumer<String> lineHandler, Mode mode) {
        this.lineHandler = lineHandler;
        this.mode = mode;
    }

    @Override
    public void accept(String chunk) {
        if (chunk.isEmpty()) {
            this.flushBuffer();
            this.lineHandler.accept("");
            return;
        }
        int lastNewline = SseLineBuffer.lastNewlineIndex(chunk);
        if (lastNewline == -1) {
            if (this.mode == Mode.PRE_SPLIT) {
                this.flushBuffer();
            }
            this.buffer.append(chunk);
            return;
        }
        this.buffer.append(chunk);
        String complete = this.buffer.substring(0, this.buffer.length() - (chunk.length() - lastNewline - 1));
        String remainder = this.buffer.substring(complete.length());
        this.buffer.setLength(0);
        this.buffer.append(remainder);
        for (String line : complete.split("\\r\\n|\\r|\\n", -1)) {
            this.lineHandler.accept(line);
        }
    }

    public void flush() {
        this.flushBuffer();
    }

    private void flushBuffer() {
        if (!this.buffer.isEmpty()) {
            this.lineHandler.accept(this.buffer.toString());
            this.buffer.setLength(0);
        }
    }

    private static int lastNewlineIndex(CharSequence seq) {
        for (int i = seq.length() - 1; i >= 0; --i) {
            char c = seq.charAt(i);
            if (c != '\n' && c != '\r') continue;
            return i;
        }
        return -1;
    }

    public static enum Mode {
        TCP_CHUNKS,
        PRE_SPLIT;

    }
}

