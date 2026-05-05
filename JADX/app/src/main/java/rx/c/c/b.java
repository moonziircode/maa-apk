package rx.c.c;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends rx.g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f18379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final c f18380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final C0287b f18381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final ThreadFactory f18382d;
    final AtomicReference<C0287b> e = new AtomicReference<>(f18381c);

    static {
        int iIntValue = Integer.getInteger("rx.scheduler.max-computation-threads", 0).intValue();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iIntValue <= 0 || iIntValue > iAvailableProcessors) {
            iIntValue = iAvailableProcessors;
        }
        f18379a = iIntValue;
        c cVar = new c(rx.c.e.c.f18438a);
        f18380b = cVar;
        cVar.ag_();
        f18381c = new C0287b(null, 0);
    }

    /* JADX INFO: renamed from: rx.c.c.b$b, reason: collision with other inner class name */
    static final class C0287b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f18387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c[] f18388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f18389c;

        C0287b(ThreadFactory threadFactory, int i) {
            this.f18387a = i;
            this.f18388b = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                this.f18388b[i2] = new c(threadFactory);
            }
        }

        public c a() {
            int i = this.f18387a;
            if (i == 0) {
                return b.f18380b;
            }
            c[] cVarArr = this.f18388b;
            long j = this.f18389c;
            this.f18389c = 1 + j;
            return cVarArr[(int) (j % ((long) i))];
        }

        public void b() {
            for (c cVar : this.f18388b) {
                cVar.ag_();
            }
        }
    }

    public b(ThreadFactory threadFactory) {
        this.f18382d = threadFactory;
        a();
    }

    @Override // rx.g
    public g.a createWorker() {
        return new a(this.e.get().a());
    }

    @Override // rx.c.c.j
    public void a() {
        C0287b c0287b = new C0287b(this.f18382d, f18379a);
        if (this.e.compareAndSet(f18381c, c0287b)) {
            return;
        }
        c0287b.b();
    }

    @Override // rx.c.c.j
    public void b() {
        C0287b c0287b;
        C0287b c0287b2;
        do {
            c0287b = this.e.get();
            c0287b2 = f18381c;
            if (c0287b == c0287b2) {
                return;
            }
        } while (!this.e.compareAndSet(c0287b, c0287b2));
        c0287b.b();
    }

    static final class a extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final rx.c.e.d f18383a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final rx.g.b f18384b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final rx.c.e.d f18385c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final c f18386d;

        a(c cVar) {
            rx.c.e.d dVar = new rx.c.e.d();
            this.f18383a = dVar;
            rx.g.b bVar = new rx.g.b();
            this.f18384b = bVar;
            this.f18385c = new rx.c.e.d(dVar, bVar);
            this.f18386d = cVar;
        }

        @Override // rx.j
        public void ag_() {
            this.f18385c.ag_();
        }

        @Override // rx.j
        public boolean b() {
            return this.f18385c.b();
        }
    }

    static final class c extends h {
        c(ThreadFactory threadFactory) {
            super(threadFactory);
        }
    }
}
