package com.google.android.gms.measurement.internal;

import java.lang.Thread;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class ev extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicLong f7780a = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private eu f7781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private eu f7782c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityBlockingQueue<et<?>> f7783d;
    private final BlockingQueue<et<?>> e;
    private final Thread.UncaughtExceptionHandler f;
    private final Thread.UncaughtExceptionHandler g;
    private final Object h;
    private final Semaphore i;
    private volatile boolean j;

    ev(ey eyVar) {
        super(eyVar);
        this.h = new Object();
        this.i = new Semaphore(2);
        this.f7783d = new PriorityBlockingQueue<>();
        this.e = new LinkedBlockingQueue();
        this.f = new es(this, "Thread death: Uncaught exception on worker thread");
        this.g = new es(this, "Thread death: Uncaught exception on network thread");
    }

    private final void a(et<?> etVar) {
        synchronized (this.h) {
            this.f7783d.add(etVar);
            eu euVar = this.f7781b;
            if (euVar == null) {
                eu euVar2 = new eu(this, "Measurement Worker", this.f7783d);
                this.f7781b = euVar2;
                euVar2.setUncaughtExceptionHandler(this.f);
                this.f7781b.start();
            } else {
                euVar.a();
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean e(ev evVar) {
        boolean z = evVar.j;
        return false;
    }

    final <T> T a(AtomicReference<T> atomicReference, long j, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.s.z_().b(runnable);
            try {
                atomicReference.wait(j);
            } catch (InterruptedException unused) {
                this.s.y_().i().a(str.length() != 0 ? "Interrupted waiting for ".concat(str) : new String("Interrupted waiting for "));
                return null;
            }
        }
        T t = atomicReference.get();
        if (t == null) {
            this.s.y_().i().a(str.length() != 0 ? "Timed out waiting for ".concat(str) : new String("Timed out waiting for "));
        }
        return t;
    }

    public final <V> Future<V> a(Callable<V> callable) throws IllegalStateException {
        m();
        com.google.android.gms.common.internal.q.a(callable);
        et<?> etVar = new et<>(this, (Callable<?>) callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f7781b) {
            if (!this.f7783d.isEmpty()) {
                this.s.y_().i().a("Callable skipped the worker queue.");
            }
            etVar.run();
        } else {
            a(etVar);
        }
        return etVar;
    }

    public final void a(Runnable runnable) throws IllegalStateException {
        m();
        com.google.android.gms.common.internal.q.a(runnable);
        et<?> etVar = new et<>(this, runnable, false, "Task exception on network thread");
        synchronized (this.h) {
            this.e.add(etVar);
            eu euVar = this.f7782c;
            if (euVar == null) {
                eu euVar2 = new eu(this, "Measurement Network", this.e);
                this.f7782c = euVar2;
                euVar2.setUncaughtExceptionHandler(this.g);
                this.f7782c.start();
            } else {
                euVar.a();
            }
        }
    }

    public final <V> Future<V> b(Callable<V> callable) throws IllegalStateException {
        m();
        com.google.android.gms.common.internal.q.a(callable);
        et<?> etVar = new et<>(this, (Callable<?>) callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f7781b) {
            etVar.run();
        } else {
            a(etVar);
        }
        return etVar;
    }

    public final void b(Runnable runnable) throws IllegalStateException {
        m();
        com.google.android.gms.common.internal.q.a(runnable);
        a(new et<>(this, runnable, false, "Task exception on worker thread"));
    }

    public final void c(Runnable runnable) throws IllegalStateException {
        m();
        com.google.android.gms.common.internal.q.a(runnable);
        a(new et<>(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean d() {
        return Thread.currentThread() == this.f7781b;
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.fs
    public final void t_() {
        if (Thread.currentThread() != this.f7782c) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.fs
    public final void u_() {
        if (Thread.currentThread() != this.f7781b) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }
}
