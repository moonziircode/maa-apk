package rx.c.c;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends AtomicReference<Thread> implements Runnable, rx.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final rx.c.e.d f18409a = new rx.c.e.d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final rx.b.a f18410b;

    public i(rx.b.a aVar) {
        this.f18410b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                lazySet(Thread.currentThread());
                this.f18410b.c();
            } catch (rx.a.f e) {
                a(new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e));
            } catch (Throwable th) {
                a(new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th));
            }
        } finally {
            ag_();
        }
    }

    void a(Throwable th) {
        rx.e.c.a(th);
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    @Override // rx.j
    public boolean b() {
        return this.f18409a.b();
    }

    @Override // rx.j
    public void ag_() {
        if (this.f18409a.b()) {
            return;
        }
        this.f18409a.ag_();
    }

    public void a(Future<?> future) {
        this.f18409a.a(new a(future));
    }

    final class a implements rx.j {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Future<?> f18412b;

        a(Future<?> future) {
            this.f18412b = future;
        }

        @Override // rx.j
        public void ag_() {
            if (i.this.get() != Thread.currentThread()) {
                this.f18412b.cancel(true);
            } else {
                this.f18412b.cancel(false);
            }
        }

        @Override // rx.j
        public boolean b() {
            return this.f18412b.isCancelled();
        }
    }
}
