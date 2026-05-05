package io.b;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f17301a = TimeUnit.MINUTES.toNanos(Long.getLong("rx2.scheduler.drift-tolerance", 15).longValue());

    public abstract b a();

    public void b() {
    }

    public io.b.b.b a(Runnable runnable) {
        return a(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        b bVarA = a();
        a aVar = new a(io.b.g.a.a(runnable), bVarA);
        bVarA.a(aVar, j, timeUnit);
        return aVar;
    }

    public static abstract class b implements io.b.b.b {
        public abstract io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit);

        public io.b.b.b a(Runnable runnable) {
            return a(runnable, 0L, TimeUnit.NANOSECONDS);
        }

        public long a(TimeUnit timeUnit) {
            return timeUnit.convert(System.currentTimeMillis(), TimeUnit.MILLISECONDS);
        }
    }

    static final class a implements io.b.b.b, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f17302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f17303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Thread f17304c;

        a(Runnable runnable, b bVar) {
            this.f17302a = runnable;
            this.f17303b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17304c = Thread.currentThread();
            try {
                this.f17302a.run();
            } finally {
                a();
                this.f17304c = null;
            }
        }

        @Override // io.b.b.b
        public void a() {
            if (this.f17304c == Thread.currentThread()) {
                b bVar = this.f17303b;
                if (bVar instanceof io.b.e.g.e) {
                    ((io.b.e.g.e) bVar).c();
                    return;
                }
            }
            this.f17303b.a();
        }
    }
}
