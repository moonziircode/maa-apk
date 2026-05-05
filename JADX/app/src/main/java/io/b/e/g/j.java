package io.b.e.g;

import io.b.j;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends io.b.j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final f f17247d;
    static final ScheduledExecutorService e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ThreadFactory f17248b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f17249c;

    static {
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(0);
        e = scheduledExecutorServiceNewScheduledThreadPool;
        scheduledExecutorServiceNewScheduledThreadPool.shutdown();
        f17247d = new f("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);
    }

    public j() {
        this(f17247d);
    }

    public j(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f17249c = atomicReference;
        this.f17248b = threadFactory;
        atomicReference.lazySet(a(threadFactory));
    }

    static ScheduledExecutorService a(ThreadFactory threadFactory) {
        return i.a(threadFactory);
    }

    @Override // io.b.j
    public void b() {
        ScheduledExecutorService scheduledExecutorService;
        ScheduledExecutorService scheduledExecutorServiceA = null;
        do {
            scheduledExecutorService = this.f17249c.get();
            if (scheduledExecutorService != e) {
                if (scheduledExecutorServiceA != null) {
                    scheduledExecutorServiceA.shutdown();
                    return;
                }
                return;
            } else if (scheduledExecutorServiceA == null) {
                scheduledExecutorServiceA = a(this.f17248b);
            }
        } while (!this.f17249c.compareAndSet(scheduledExecutorService, scheduledExecutorServiceA));
    }

    @Override // io.b.j
    public j.b a() {
        return new a(this.f17249c.get());
    }

    @Override // io.b.j
    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        g gVar = new g(io.b.g.a.a(runnable));
        try {
            if (j <= 0) {
                futureSchedule = this.f17249c.get().submit(gVar);
            } else {
                futureSchedule = this.f17249c.get().schedule(gVar, j, timeUnit);
            }
            gVar.a(futureSchedule);
            return gVar;
        } catch (RejectedExecutionException e2) {
            io.b.g.a.a(e2);
            return io.b.e.a.c.INSTANCE;
        }
    }

    static final class a extends j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ScheduledExecutorService f17250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.b.a f17251b = new io.b.b.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f17252c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f17250a = scheduledExecutorService;
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            Future<?> futureSchedule;
            if (this.f17252c) {
                return io.b.e.a.c.INSTANCE;
            }
            h hVar = new h(io.b.g.a.a(runnable), this.f17251b);
            this.f17251b.a(hVar);
            try {
                if (j <= 0) {
                    futureSchedule = this.f17250a.submit((Callable) hVar);
                } else {
                    futureSchedule = this.f17250a.schedule((Callable) hVar, j, timeUnit);
                }
                hVar.a(futureSchedule);
                return hVar;
            } catch (RejectedExecutionException e) {
                a();
                io.b.g.a.a(e);
                return io.b.e.a.c.INSTANCE;
            }
        }

        @Override // io.b.b.b
        public void a() {
            if (this.f17252c) {
                return;
            }
            this.f17252c = true;
            this.f17251b.a();
        }
    }
}
