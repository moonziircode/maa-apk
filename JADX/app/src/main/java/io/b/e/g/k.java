package io.b.e.g;

import io.b.j;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends io.b.j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k f17253b = new k();

    public static k c() {
        return f17253b;
    }

    @Override // io.b.j
    public j.b a() {
        return new c();
    }

    k() {
    }

    @Override // io.b.j
    public io.b.b.b a(Runnable runnable) {
        io.b.g.a.a(runnable).run();
        return io.b.e.a.c.INSTANCE;
    }

    @Override // io.b.j
    public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
        try {
            timeUnit.sleep(j);
            io.b.g.a.a(runnable).run();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            io.b.g.a.a(e);
        }
        return io.b.e.a.c.INSTANCE;
    }

    static final class c extends j.b implements io.b.b.b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f17263c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PriorityBlockingQueue<b> f17261a = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicInteger f17264d = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f17262b = new AtomicInteger();

        c() {
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable) {
            return a(runnable, a(TimeUnit.MILLISECONDS));
        }

        @Override // io.b.j.b
        public io.b.b.b a(Runnable runnable, long j, TimeUnit timeUnit) {
            long jA = a(TimeUnit.MILLISECONDS) + timeUnit.toMillis(j);
            return a(new a(runnable, this, jA), jA);
        }

        io.b.b.b a(Runnable runnable, long j) {
            if (this.f17263c) {
                return io.b.e.a.c.INSTANCE;
            }
            b bVar = new b(runnable, Long.valueOf(j), this.f17262b.incrementAndGet());
            this.f17261a.add(bVar);
            if (this.f17264d.getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f17263c) {
                    b bVarPoll = this.f17261a.poll();
                    if (bVarPoll != null) {
                        if (!bVarPoll.f17260d) {
                            bVarPoll.f17257a.run();
                        }
                    } else {
                        iAddAndGet = this.f17264d.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return io.b.e.a.c.INSTANCE;
                        }
                    }
                }
                this.f17261a.clear();
                return io.b.e.a.c.INSTANCE;
            }
            return io.b.b.c.a(new a(bVar));
        }

        @Override // io.b.b.b
        public void a() {
            this.f17263c = true;
        }

        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final b f17265a;

            a(b bVar) {
                this.f17265a = bVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f17265a.f17260d = true;
                c.this.f17261a.remove(this.f17265a);
            }
        }
    }

    static final class b implements Comparable<b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f17257a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f17258b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f17259c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f17260d;

        b(Runnable runnable, Long l, int i) {
            this.f17257a = runnable;
            this.f17258b = l.longValue();
            this.f17259c = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(b bVar) {
            int iA = io.b.e.b.b.a(this.f17258b, bVar.f17258b);
            return iA == 0 ? io.b.e.b.b.a(this.f17259c, bVar.f17259c) : iA;
        }
    }

    static final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f17254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f17255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17256c;

        a(Runnable runnable, c cVar, long j) {
            this.f17254a = runnable;
            this.f17255b = cVar;
            this.f17256c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f17255b.f17263c) {
                return;
            }
            long jA = this.f17255b.a(TimeUnit.MILLISECONDS);
            long j = this.f17256c;
            if (j > jA) {
                try {
                    Thread.sleep(j - jA);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    io.b.g.a.a(e);
                    return;
                }
            }
            if (this.f17255b.f17263c) {
                return;
            }
            this.f17254a.run();
        }
    }
}
