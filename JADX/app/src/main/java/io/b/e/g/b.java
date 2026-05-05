package io.b.e.g;

import io.b.j;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends io.b.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final C0263b f17208b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final f f17209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f17210d = a(Runtime.getRuntime().availableProcessors(), Integer.getInteger("rx2.computation-threads", 0).intValue());
    static final c e;
    final ThreadFactory f;
    final AtomicReference<C0263b> g;

    static int a(int i, int i2) {
        return (i2 <= 0 || i2 > i) ? i : i2;
    }

    static {
        c cVar = new c(new f("RxComputationShutdown"));
        e = cVar;
        cVar.a();
        f fVar = new f("RxComputationThreadPool", Math.max(1, Math.min(10, Integer.getInteger("rx2.computation-priority", 5).intValue())), true);
        f17209c = fVar;
        C0263b c0263b = new C0263b(0, fVar);
        f17208b = c0263b;
        c0263b.b();
    }

    /* JADX INFO: renamed from: io.b.e.g.b$b, reason: collision with other inner class name */
    static final class C0263b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f17215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f17216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f17217c;

        C0263b(int i, ThreadFactory threadFactory) {
            this.f17215a = i;
            this.f17216b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f17216b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.f17215a;
            if (i == 0) {
                return b.e;
            }
            c[] cVarArr = this.f17216b;
            long j = this.f17217c;
            this.f17217c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.f17216b) {
                cVar.a();
            }
        }
    }

    public b() {
        this(f17209c);
    }

    public b(ThreadFactory threadFactory) {
        this.f = threadFactory;
        this.g = new AtomicReference<>(f17208b);
        b();
    }

    @Override // io.b.j
    public j.b a() {
        return new a(this.g.get().a());
    }

    @Override // io.b.j
    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.g.get().a().b(runnable, j, timeUnit);
    }

    @Override // io.b.j
    public void b() {
        C0263b c0263b = new C0263b(f17210d, this.f);
        if (this.g.compareAndSet(f17208b, c0263b)) {
            return;
        }
        c0263b.b();
    }

    static final class a extends j.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile boolean f17211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.b.e.a.d f17212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final io.b.b.a f17213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.b.e.a.d f17214d;
        private final c e;

        a(c cVar) {
            this.e = cVar;
            io.b.e.a.d dVar = new io.b.e.a.d();
            this.f17212b = dVar;
            io.b.b.a aVar = new io.b.b.a();
            this.f17213c = aVar;
            io.b.e.a.d dVar2 = new io.b.e.a.d();
            this.f17214d = dVar2;
            dVar2.a(dVar);
            dVar2.a(aVar);
        }

        @Override // io.b.b.b
        public void a() {
            if (this.f17211a) {
                return;
            }
            this.f17211a = true;
            this.f17214d.a();
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable) {
            if (this.f17211a) {
                return io.b.e.a.c.INSTANCE;
            }
            return this.e.a(runnable, 0L, TimeUnit.MILLISECONDS, this.f17212b);
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            if (this.f17211a) {
                return io.b.e.a.c.INSTANCE;
            }
            return this.e.a(runnable, j, timeUnit, this.f17213c);
        }
    }

    static final class c extends e {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }
}
