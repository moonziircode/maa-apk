package rx.c.c;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends rx.g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c f18363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C0286a f18364b;
    private static final long e;
    private static final TimeUnit f = TimeUnit.SECONDS;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ThreadFactory f18365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<C0286a> f18366d = new AtomicReference<>(f18364b);

    static {
        c cVar = new c(rx.c.e.c.f18438a);
        f18363a = cVar;
        cVar.ag_();
        C0286a c0286a = new C0286a(null, 0L, null);
        f18364b = c0286a;
        c0286a.d();
        e = Integer.getInteger("rx.io-scheduler.keepalive", 60).intValue();
    }

    /* JADX INFO: renamed from: rx.c.c.a$a, reason: collision with other inner class name */
    static final class C0286a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ThreadFactory f18367a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f18368b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ConcurrentLinkedQueue<c> f18369c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final rx.g.b f18370d;
        private final ScheduledExecutorService e;
        private final Future<?> f;

        C0286a(final ThreadFactory threadFactory, long j, TimeUnit timeUnit) {
            ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay;
            this.f18367a = threadFactory;
            long nanos = timeUnit != null ? timeUnit.toNanos(j) : 0L;
            this.f18368b = nanos;
            this.f18369c = new ConcurrentLinkedQueue<>();
            this.f18370d = new rx.g.b();
            ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = null;
            if (timeUnit != null) {
                scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1, new ThreadFactory() { // from class: rx.c.c.a.a.1
                    @Override // java.util.concurrent.ThreadFactory
                    public Thread newThread(Runnable runnable) {
                        Thread threadNewThread = threadFactory.newThread(runnable);
                        threadNewThread.setName(threadNewThread.getName() + " (Evictor)");
                        return threadNewThread;
                    }
                });
                h.b(scheduledExecutorServiceNewScheduledThreadPool);
                scheduledFutureScheduleWithFixedDelay = scheduledExecutorServiceNewScheduledThreadPool.scheduleWithFixedDelay(new Runnable() { // from class: rx.c.c.a.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        C0286a.this.b();
                    }
                }, nanos, nanos, TimeUnit.NANOSECONDS);
            } else {
                scheduledFutureScheduleWithFixedDelay = null;
            }
            this.e = scheduledExecutorServiceNewScheduledThreadPool;
            this.f = scheduledFutureScheduleWithFixedDelay;
        }

        c a() {
            if (this.f18370d.b()) {
                return a.f18363a;
            }
            while (!this.f18369c.isEmpty()) {
                c cVarPoll = this.f18369c.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
            }
            c cVar = new c(this.f18367a);
            this.f18370d.a(cVar);
            return cVar;
        }

        void a(c cVar) {
            cVar.a(c() + this.f18368b);
            this.f18369c.offer(cVar);
        }

        void b() {
            if (this.f18369c.isEmpty()) {
                return;
            }
            long jC = c();
            for (c cVar : this.f18369c) {
                if (cVar.c() > jC) {
                    return;
                }
                if (this.f18369c.remove(cVar)) {
                    this.f18370d.b(cVar);
                }
            }
        }

        long c() {
            return System.nanoTime();
        }

        void d() {
            try {
                Future<?> future = this.f;
                if (future != null) {
                    future.cancel(true);
                }
                ScheduledExecutorService scheduledExecutorService = this.e;
                if (scheduledExecutorService != null) {
                    scheduledExecutorService.shutdownNow();
                }
            } finally {
                this.f18370d.ag_();
            }
        }
    }

    public a(ThreadFactory threadFactory) {
        this.f18365c = threadFactory;
        a();
    }

    @Override // rx.c.c.j
    public void a() {
        C0286a c0286a = new C0286a(this.f18365c, e, f);
        if (this.f18366d.compareAndSet(f18364b, c0286a)) {
            return;
        }
        c0286a.d();
    }

    @Override // rx.c.c.j
    public void b() {
        C0286a c0286a;
        C0286a c0286a2;
        do {
            c0286a = this.f18366d.get();
            c0286a2 = f18364b;
            if (c0286a == c0286a2) {
                return;
            }
        } while (!this.f18366d.compareAndSet(c0286a, c0286a2));
        c0286a.d();
    }

    @Override // rx.g
    public g.a createWorker() {
        return new b(this.f18366d.get());
    }

    static final class b extends g.a implements rx.b.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final C0286a f18376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f18377d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final rx.g.b f18375b = new rx.g.b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f18374a = new AtomicBoolean();

        b(C0286a c0286a) {
            this.f18376c = c0286a;
            this.f18377d = c0286a.a();
        }

        @Override // rx.j
        public void ag_() {
            if (this.f18374a.compareAndSet(false, true)) {
                this.f18377d.a(this);
            }
            this.f18375b.ag_();
        }

        @Override // rx.b.a
        public void c() {
            this.f18376c.a(this.f18377d);
        }

        @Override // rx.j
        public boolean b() {
            return this.f18375b.b();
        }
    }

    static final class c extends h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f18378c;

        c(ThreadFactory threadFactory) {
            super(threadFactory);
            this.f18378c = 0L;
        }

        public long c() {
            return this.f18378c;
        }

        public void a(long j) {
            this.f18378c = j;
        }
    }
}
