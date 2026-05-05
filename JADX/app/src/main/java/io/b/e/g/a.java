package io.b.e.g;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
abstract class a extends AtomicReference<Future<?>> implements io.b.b.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final FutureTask<Void> f17204c = new FutureTask<>(io.b.e.b.a.f17117b, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final FutureTask<Void> f17205d = new FutureTask<>(io.b.e.b.a.f17117b, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Runnable f17206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Thread f17207b;

    a(Runnable runnable) {
        this.f17206a = runnable;
    }

    @Override // io.b.b.b
    public final void a() {
        FutureTask<Void> futureTask;
        Future<?> future = get();
        if (future == f17204c || future == (futureTask = f17205d) || !compareAndSet(future, futureTask) || future == null) {
            return;
        }
        future.cancel(this.f17207b != Thread.currentThread());
    }

    public final void a(Future<?> future) {
        Future<?> future2;
        do {
            future2 = get();
            if (future2 == f17204c) {
                return;
            }
            if (future2 == f17205d) {
                future.cancel(this.f17207b != Thread.currentThread());
                return;
            }
        } while (!compareAndSet(future2, future));
    }
}
