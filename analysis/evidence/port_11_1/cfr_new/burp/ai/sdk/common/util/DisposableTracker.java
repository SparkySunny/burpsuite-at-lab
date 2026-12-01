/*
 * Decompiled with CFR 0.152.
 */
package burp.ai.sdk.common.util;

import java.util.concurrent.atomic.AtomicBoolean;
import org.reactivestreams.Subscription;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.publisher.Mono;

public class DisposableTracker
implements AutoCloseable {
    private final Disposable.Composite disposables = Disposables.composite();
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final Object lock = new Object();

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public boolean track(Disposable d) {
        Object object = this.lock;
        synchronized (object) {
            if (this.closed.get()) {
                d.dispose();
                return false;
            }
            if (!this.disposables.add(d)) {
                if (!d.isDisposed()) {
                    d.dispose();
                }
                return false;
            }
            return true;
        }
    }

    public <T> Mono<T> trackOperation(Mono<T> operation) {
        return Mono.defer(() -> {
            Disposable.Swap handle = Disposables.swap();
            this.track(handle);
            return operation.doOnSubscribe(subscription -> handle.replace(new Disposable(){
                private final AtomicBoolean disposed = new AtomicBoolean(false);
                final /* synthetic */ Subscription val$subscription;
                {
                    this.val$subscription = subscription;
                }

                @Override
                public void dispose() {
                    if (this.disposed.compareAndSet(false, true)) {
                        this.val$subscription.cancel();
                    }
                }

                @Override
                public boolean isDisposed() {
                    return this.disposed.get();
                }
            })).doFinally(signal -> this.disposables.remove(handle));
        });
    }

    public void untrack(Disposable d) {
        this.disposables.remove(d);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void close() {
        Object object = this.lock;
        synchronized (object) {
            if (this.closed.compareAndSet(false, true)) {
                this.disposables.dispose();
            }
        }
    }

    public boolean isClosed() {
        return this.closed.get();
    }

    public int size() {
        return this.disposables.size();
    }
}

