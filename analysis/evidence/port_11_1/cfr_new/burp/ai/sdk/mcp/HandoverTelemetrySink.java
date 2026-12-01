/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import burp.ai.sdk.mcp.HandoverLifecycleEvent;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;

@FunctionalInterface
public interface HandoverTelemetrySink {
    public void accept(HandoverLifecycleEvent var1);

    public static HandoverTelemetrySink noop() {
        return ignored -> {};
    }

    public static Delivery async(HandoverTelemetrySink sink, Consumer<Throwable> deliveryFailureReporter) {
        return new AsyncDelivery(sink, deliveryFailureReporter);
    }

    public static final class AsyncDelivery
    implements Delivery {
        private static final int CAPACITY = 64;
        private final HandoverTelemetrySink sink;
        private final Consumer<Throwable> deliveryFailureReporter;
        private final AtomicLong failureCount = new AtomicLong();
        private final ThreadPoolExecutor executor;

        private AsyncDelivery(HandoverTelemetrySink sink, Consumer<Throwable> deliveryFailureReporter) {
            this.sink = Objects.requireNonNull(sink, "sink");
            this.deliveryFailureReporter = Objects.requireNonNull(deliveryFailureReporter, "deliveryFailureReporter");
            ThreadFactory threadFactory = task -> {
                Thread thread2 = new Thread(task, "mcp-handover-telemetry");
                thread2.setDaemon(true);
                return thread2;
            };
            this.executor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new ArrayBlockingQueue<Runnable>(64), threadFactory, new ThreadPoolExecutor.AbortPolicy());
        }

        @Override
        public void accept(HandoverLifecycleEvent event) {
            Objects.requireNonNull(event, "event");
            try {
                this.executor.execute(() -> this.deliver(event));
            }
            catch (RejectedExecutionException rejected) {
                this.failureCount.incrementAndGet();
            }
        }

        private void deliver(HandoverLifecycleEvent event) {
            try {
                this.sink.accept(event);
            }
            catch (Throwable failure) {
                this.failureCount.incrementAndGet();
                try {
                    this.deliveryFailureReporter.accept(failure);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }

        @Override
        public long failureCount() {
            return this.failureCount.get();
        }

        @Override
        public void close() {
            this.executor.shutdownNow();
        }
    }

    public static interface Delivery
    extends HandoverTelemetrySink,
    AutoCloseable {
        public long failureCount();

        @Override
        public void close();
    }
}

