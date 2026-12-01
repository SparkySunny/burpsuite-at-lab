/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.mcp;

import burp.ai.sdk.mcp.ActivationResult;
import burp.ai.sdk.mcp.ConnectionHandoverState;
import burp.ai.sdk.mcp.HandoverLifecycleEvent;
import burp.ai.sdk.mcp.HandoverTelemetrySink;
import java.time.Duration;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

public interface ConnectionHandoverManager
extends AutoCloseable {
    public Mono<ActivationResult> rotate();

    public ConnectionHandoverState state();

    public Flux<HandoverLifecycleEvent> events();

    default public Flux<burp.ai.sdk.mcp.HandoverLifecycleEvent> telemetry() {
        return this.events().map(ConnectionHandoverManager::toTelemetryEvent);
    }

    default public Flux<burp.ai.sdk.mcp.HandoverLifecycleEvent> telemetry(HandoverTelemetrySink sink, Consumer<Throwable> deliveryFailureReporter) {
        Objects.requireNonNull(sink, "sink");
        Objects.requireNonNull(deliveryFailureReporter, "deliveryFailureReporter");
        return Flux.using(() -> Schedulers.newSingle("mcp-manager-telemetry", true), scheduler -> this.telemetry().publishOn((Scheduler)scheduler, 64).doOnNext(event -> {
            try {
                sink.accept((burp.ai.sdk.mcp.HandoverLifecycleEvent)event);
            }
            catch (Throwable failure) {
                try {
                    deliveryFailureReporter.accept(failure);
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
        }), Scheduler::dispose);
    }

    default public Flux<burp.ai.sdk.mcp.HandoverLifecycleEvent> telemetry(HandoverTelemetrySink sink) {
        return this.telemetry(sink, ignored -> {});
    }

    private static burp.ai.sdk.mcp.HandoverLifecycleEvent toTelemetryEvent(HandoverLifecycleEvent event) {
        return new burp.ai.sdk.mcp.HandoverLifecycleEvent(HandoverLifecycleEvent.Phase.valueOf(event.event().name()), HandoverLifecycleEvent.Outcome.valueOf(event.outcome().name()), HandoverLifecycleEvent.Reason.valueOf(event.reason().name()), event.elapsed(), event.correlationId() == null ? null : event.correlationId().toString());
    }

    public record HandoverLifecycleEvent(Event event, Outcome outcome, Reason reason, Duration elapsed, @Nullable UUID correlationId) {

        public static enum Event {
            CANDIDATE,
            ACTIVATION,
            DRAIN,
            FALLBACK;

        }

        public static enum Outcome {
            ACCEPTED,
            ACTIVATED,
            ALREADY_ACTIVATED,
            COMPLETED,
            FAILED,
            INVALID,
            MISSING,
            REJECTED,
            READY,
            TIMEOUT;

        }

        public static enum Reason {
            NEGOTIATED,
            LEGACY,
            DISABLED,
            READY,
            UNSUPPORTED,
            APPLICATION_UNRESPONSIVE,
            GATEWAY_DRAINING,
            CLIENT_DISCONNECTED,
            INVALID_PAYLOAD,
            MISSING_PAYLOAD,
            UNKNOWN;

        }
    }
}

