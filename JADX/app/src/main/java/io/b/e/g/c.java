package io.b.e.g;

import io.b.j;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends io.b.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final f f17218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f f17219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final C0264c f17220d;
    static final a g;
    private static final TimeUnit h = TimeUnit.SECONDS;
    final ThreadFactory e;
    final AtomicReference<a> f;

    static {
        C0264c c0264c = new C0264c(new f("RxCachedThreadSchedulerShutdown"));
        f17220d = c0264c;
        c0264c.a();
        int iMax = Math.max(1, Math.min(10, Integer.getInteger("rx2.io-priority", 5).intValue()));
        f fVar = new f("RxCachedThreadScheduler", iMax);
        f17218b = fVar;
        f17219c = new f("RxCachedWorkerPoolEvictor", iMax);
        a aVar = new a(0L, null, fVar);
        g = aVar;
        aVar.d();
    }

    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.b.a f17221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f17222b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ConcurrentLinkedQueue<C0264c> f17223c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final ScheduledExecutorService f17224d;
        private final Future<?> e;
        private final ThreadFactory f;

        a(long j, TimeUnit timeUnit, ThreadFactory threadFactory) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f17222b = nanos;
            this.f17223c = new ConcurrentLinkedQueue<>();
            this.f17221a = new io.b.b.a();
            this.f = threadFactory;
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = null;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, c.f17219c);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(this, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.f17224d = scheduledExecutorServiceNewScheduledThreadPool;
            this.e = scheduledFutureScheduleWithFixedDelay;
        }

        @Override // java.lang.Runnable
        public void run() {
            b();
        }

        C0264c a() {
            if (this.f17221a.b()) {
                return c.f17220d;
            }
            while (!this.f17223c.isEmpty()) {
                C0264c c0264cPoll = this.f17223c.poll();
                if (c0264cPoll != null) {
                    return c0264cPoll;
                }
            }
            C0264c c0264c = new C0264c(this.f);
            this.f17221a.a(c0264c);
            return c0264c;
        }

        void a(C0264c c0264c) {
            c0264c.a(c() + this.f17222b);
            this.f17223c.offer(c0264c);
        }

        void b() {
            if (this.f17223c.isEmpty()) {
                return;
            }
            long jC = c();
            for (C0264c c0264c : this.f17223c) {
                if (c0264c.b() > jC) {
                    return;
                }
                if (this.f17223c.remove(c0264c)) {
                    this.f17221a.b(c0264c);
                }
            }
        }

        long c() {
            return System.nanoTime();
        }

        void d() {
            this.f17221a.a();
            Future<?> future = this.e;
            if (future != null) {
                future.cancel(true);
            }
            ScheduledExecutorService scheduledExecutorService = this.f17224d;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdownNow();
            }
        }
    }

    public c() {
        this(f17218b);
    }

    public c(ThreadFactory threadFactory) {
        this.e = threadFactory;
        this.f = new AtomicReference<>(g);
        b();
    }

    @Override // io.b.j
    public void b() {
        a aVar = new a(60L, h, this.e);
        if (this.f.compareAndSet(g, aVar)) {
            return;
        }
        aVar.d();
    }

    @Override // io.b.j
    public j.b a() {
        return new b(this.f.get());
    }

    static final class b extends j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f17225a = new AtomicBoolean();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.b.b.a f17226b = new io.b.b.a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final a f17227c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final C0264c f17228d;

        b(a aVar) {
            this.f17227c = aVar;
            this.f17228d = aVar.a();
        }

        @Override // io.b.b.b
        public void a() {
            if (this.f17225a.compareAndSet(false, true)) {
                this.f17226b.a();
                this.f17227c.a(this.f17228d);
            }
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f17226b.b()) {
                return io.b.e.a.c.INSTANCE;
            }
            return this.f17228d.a(runnable, j, timeUnit, this.f17226b);
        }
    }

    /* JADX INFO: renamed from: io.b.e.g.c$c, reason: collision with other inner class name */
    static final class C0264c extends e {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f17229b;

        C0264c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f17229b = 0L;
        }

        public long b() {
            return this.f17229b;
        }

        public void a(long j) {
            this.f17229b = j;
        }
    }
}
