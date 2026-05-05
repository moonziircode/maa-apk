package rx.c.c;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends rx.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f18425a = new l();

    @Override // rx.g
    public g.a createWorker() {
        return new a();
    }

    private l() {
    }

    static final class a extends g.a implements rx.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicInteger f18426a = new AtomicInteger();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final PriorityBlockingQueue<Object> f18427b = new PriorityBlockingQueue<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final rx.g.a f18428c = new rx.g.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final AtomicInteger f18429d = new AtomicInteger();

        a() {
        }

        @Override // rx.j
        public void ag_() {
            this.f18428c.ag_();
        }

        @Override // rx.j
        public boolean b() {
            return this.f18428c.b();
        }
    }
}
