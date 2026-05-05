package io.b.e.g;

import io.b.j;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class e extends j.b implements io.b.b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile boolean f17232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f17233b;

    public e(ThreadFactory threadFactory) {
        this.f17233b = i.a(threadFactory);
    }

    @Override // io.b.j.b
    public io.b.b.b a(Runnable runnable) {
        return a(runnable, 0L, null);
    }

    @Override // io.b.j.b
    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        if (this.f17232a) {
            return io.b.e.a.c.INSTANCE;
        }
        return a(runnable, j, timeUnit, null);
    }

    public io.b.b.b b(Runnable runnable, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        g gVar = new g(io.b.g.a.a(runnable));
        try {
            if (j <= 0) {
                futureSchedule = this.f17233b.submit(gVar);
            } else {
                futureSchedule = this.f17233b.schedule(gVar, j, timeUnit);
            }
            gVar.a(futureSchedule);
            return gVar;
        } catch (RejectedExecutionException e) {
            io.b.g.a.a(e);
            return io.b.e.a.c.INSTANCE;
        }
    }

    public h a(Runnable runnable, long j, TimeUnit timeUnit, io.b.e.a.a aVar) {
        Future<?> futureSchedule;
        h hVar = new h(io.b.g.a.a(runnable), aVar);
        if (aVar != null && !aVar.a(hVar)) {
            return hVar;
        }
        try {
            if (j <= 0) {
                futureSchedule = this.f17233b.submit((Callable) hVar);
            } else {
                futureSchedule = this.f17233b.schedule((Callable) hVar, j, timeUnit);
            }
            hVar.a(futureSchedule);
        } catch (RejectedExecutionException e) {
            if (aVar != null) {
                aVar.b(hVar);
            }
            io.b.g.a.a(e);
        }
        return hVar;
    }

    @Override // io.b.b.b
    public void a() {
        if (this.f17232a) {
            return;
        }
        this.f17232a = true;
        this.f17233b.shutdownNow();
    }

    public void c() {
        if (this.f17232a) {
            return;
        }
        this.f17232a = true;
        this.f17233b.shutdown();
    }
}
