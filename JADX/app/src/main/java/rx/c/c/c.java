package rx.c.c;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends rx.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f18390a;

    public c(Executor executor) {
        this.f18390a = executor;
    }

    @Override // rx.g
    public g.a createWorker() {
        return new a(this.f18390a);
    }

    static final class a extends g.a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Executor f18391a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final ConcurrentLinkedQueue<i> f18393c = new ConcurrentLinkedQueue<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f18394d = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final rx.g.b f18392b = new rx.g.b();
        final ScheduledExecutorService e = d.c();

        public a(Executor executor) {
            this.f18391a = executor;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.f18392b.b()) {
                i iVarPoll = this.f18393c.poll();
                if (iVarPoll == null) {
                    return;
                }
                if (!iVarPoll.b()) {
                    if (!this.f18392b.b()) {
                        iVarPoll.run();
                    } else {
                        this.f18393c.clear();
                        return;
                    }
                }
                if (this.f18394d.decrementAndGet() == 0) {
                    return;
                }
            }
            this.f18393c.clear();
        }

        @Override // rx.j
        public boolean b() {
            return this.f18392b.b();
        }

        @Override // rx.j
        public void ag_() {
            this.f18392b.ag_();
            this.f18393c.clear();
        }
    }
}
