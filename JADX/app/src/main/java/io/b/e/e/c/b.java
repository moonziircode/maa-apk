package io.b.e.e.c;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class b<T, U> extends io.b.e.e.c.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.b.d.e<? super T, ? extends io.b.h<? extends U>> f17135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f17136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.b.e.h.c f17137d;

    public b(io.b.h<T> hVar, io.b.d.e<? super T, ? extends io.b.h<? extends U>> eVar, int i, io.b.e.h.c cVar) {
        super(hVar);
        this.f17135b = eVar;
        this.f17137d = cVar;
        this.f17136c = Math.max(8, i);
    }

    @Override // io.b.g
    public void b(io.b.i<? super U> iVar) {
        if (i.a(this.f17134a, iVar, this.f17135b)) {
            return;
        }
        if (this.f17137d == io.b.e.h.c.IMMEDIATE) {
            this.f17134a.a(new C0262b(new io.b.f.a(iVar), this.f17135b, this.f17136c));
        } else {
            this.f17134a.a(new a(iVar, this.f17135b, this.f17136c, this.f17137d == io.b.e.h.c.END));
        }
    }

    /* JADX INFO: renamed from: io.b.e.e.c.b$b, reason: collision with other inner class name */
    static final class C0262b<T, U> extends AtomicInteger implements io.b.b.b, io.b.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super U> f17144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.d.e<? super T, ? extends io.b.h<? extends U>> f17145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<U> f17146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f17147d;
        io.b.e.c.e<T> e;
        io.b.b.b f;
        volatile boolean g;
        volatile boolean h;
        volatile boolean i;
        int j;

        C0262b(io.b.i<? super U> iVar, io.b.d.e<? super T, ? extends io.b.h<? extends U>> eVar, int i) {
            this.f17144a = iVar;
            this.f17145b = eVar;
            this.f17147d = i;
            this.f17146c = new a<>(iVar, this);
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.a(this.f, bVar)) {
                this.f = bVar;
                if (bVar instanceof io.b.e.c.a) {
                    io.b.e.c.a aVar = (io.b.e.c.a) bVar;
                    int iA = aVar.a(3);
                    if (iA == 1) {
                        this.j = iA;
                        this.e = aVar;
                        this.i = true;
                        this.f17144a.a(this);
                        c();
                        return;
                    }
                    if (iA == 2) {
                        this.j = iA;
                        this.e = aVar;
                        this.f17144a.a(this);
                        return;
                    }
                }
                this.e = new io.b.e.f.b(this.f17147d);
                this.f17144a.a(this);
            }
        }

        @Override // io.b.i
        public void a_(T t) {
            if (this.i) {
                return;
            }
            if (this.j == 0) {
                this.e.a(t);
            }
            c();
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.i) {
                io.b.g.a.a(th);
                return;
            }
            this.i = true;
            a();
            this.f17144a.a(th);
        }

        @Override // io.b.i
        public void U_() {
            if (this.i) {
                return;
            }
            this.i = true;
            c();
        }

        void b() {
            this.g = false;
            c();
        }

        @Override // io.b.b.b
        public void a() {
            this.h = true;
            this.f17146c.b();
            this.f.a();
            if (getAndIncrement() == 0) {
                this.e.d();
            }
        }

        void c() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.h) {
                if (!this.g) {
                    boolean z = this.i;
                    try {
                        T tB = this.e.b();
                        boolean z2 = tB == null;
                        if (z && z2) {
                            this.h = true;
                            this.f17144a.U_();
                            return;
                        } else if (!z2) {
                            try {
                                io.b.h hVar = (io.b.h) io.b.e.b.b.a(this.f17145b.a(tB), "The mapper returned a null ObservableSource");
                                this.g = true;
                                hVar.a(this.f17146c);
                            } catch (Throwable th) {
                                io.b.c.b.b(th);
                                a();
                                this.e.d();
                                this.f17144a.a(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        io.b.c.b.b(th2);
                        a();
                        this.e.d();
                        this.f17144a.a(th2);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.e.d();
        }

        /* JADX INFO: renamed from: io.b.e.e.c.b$b$a */
        static final class a<U> extends AtomicReference<io.b.b.b> implements io.b.i<U> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.b.i<? super U> f17148a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final C0262b<?, ?> f17149b;

            a(io.b.i<? super U> iVar, C0262b<?, ?> c0262b) {
                this.f17148a = iVar;
                this.f17149b = c0262b;
            }

            @Override // io.b.i
            public void a(io.b.b.b bVar) {
                io.b.e.a.b.a(this, bVar);
            }

            @Override // io.b.i
            public void a_(U u) {
                this.f17148a.a_(u);
            }

            @Override // io.b.i
            public void a(Throwable th) {
                this.f17149b.a();
                this.f17148a.a(th);
            }

            @Override // io.b.i
            public void U_() {
                this.f17149b.b();
            }

            void b() {
                io.b.e.a.b.a(this);
            }
        }
    }

    static final class a<T, R> extends AtomicInteger implements io.b.b.b, io.b.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super R> f17138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.d.e<? super T, ? extends io.b.h<? extends R>> f17139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f17140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.b.e.h.b f17141d = new io.b.e.h.b();
        final C0261a<R> e;
        final boolean f;
        io.b.e.c.e<T> g;
        io.b.b.b h;
        volatile boolean i;
        volatile boolean j;
        volatile boolean k;
        int l;

        a(io.b.i<? super R> iVar, io.b.d.e<? super T, ? extends io.b.h<? extends R>> eVar, int i, boolean z) {
            this.f17138a = iVar;
            this.f17139b = eVar;
            this.f17140c = i;
            this.f = z;
            this.e = new C0261a<>(iVar, this);
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.a(this.h, bVar)) {
                this.h = bVar;
                if (bVar instanceof io.b.e.c.a) {
                    io.b.e.c.a aVar = (io.b.e.c.a) bVar;
                    int iA = aVar.a(3);
                    if (iA == 1) {
                        this.l = iA;
                        this.g = aVar;
                        this.j = true;
                        this.f17138a.a(this);
                        b();
                        return;
                    }
                    if (iA == 2) {
                        this.l = iA;
                        this.g = aVar;
                        this.f17138a.a(this);
                        return;
                    }
                }
                this.g = new io.b.e.f.b(this.f17140c);
                this.f17138a.a(this);
            }
        }

        @Override // io.b.i
        public void a_(T t) {
            if (this.l == 0) {
                this.g.a(t);
            }
            b();
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.f17141d.a(th)) {
                this.j = true;
                b();
            } else {
                io.b.g.a.a(th);
            }
        }

        @Override // io.b.i
        public void U_() {
            this.j = true;
            b();
        }

        @Override // io.b.b.b
        public void a() {
            this.k = true;
            this.h.a();
            this.e.b();
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.b.i<? super R> iVar = this.f17138a;
            io.b.e.c.e<T> eVar = this.g;
            io.b.e.h.b bVar = this.f17141d;
            while (true) {
                if (!this.i) {
                    if (this.k) {
                        eVar.d();
                        return;
                    }
                    if (!this.f && bVar.get() != null) {
                        eVar.d();
                        this.k = true;
                        iVar.a(bVar.a());
                        return;
                    }
                    boolean z = this.j;
                    try {
                        T tB = eVar.b();
                        boolean z2 = tB == null;
                        if (z && z2) {
                            this.k = true;
                            Throwable thA = bVar.a();
                            if (thA != null) {
                                iVar.a(thA);
                                return;
                            } else {
                                iVar.U_();
                                return;
                            }
                        }
                        if (!z2) {
                            try {
                                io.b.h hVar = (io.b.h) io.b.e.b.b.a(this.f17139b.a(tB), "The mapper returned a null ObservableSource");
                                if (hVar instanceof Callable) {
                                    try {
                                        a.a.a aVar = (Object) ((Callable) hVar).call();
                                        if (aVar != null && !this.k) {
                                            iVar.a_(aVar);
                                        }
                                    } catch (Throwable th) {
                                        io.b.c.b.b(th);
                                        bVar.a(th);
                                    }
                                } else {
                                    this.i = true;
                                    hVar.a(this.e);
                                }
                            } catch (Throwable th2) {
                                io.b.c.b.b(th2);
                                this.k = true;
                                this.h.a();
                                eVar.d();
                                bVar.a(th2);
                                iVar.a(bVar.a());
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        io.b.c.b.b(th3);
                        this.k = true;
                        this.h.a();
                        bVar.a(th3);
                        iVar.a(bVar.a());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: io.b.e.e.c.b$a$a, reason: collision with other inner class name */
        static final class C0261a<R> extends AtomicReference<io.b.b.b> implements io.b.i<R> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.b.i<? super R> f17142a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<?, R> f17143b;

            C0261a(io.b.i<? super R> iVar, a<?, R> aVar) {
                this.f17142a = iVar;
                this.f17143b = aVar;
            }

            @Override // io.b.i
            public void a(io.b.b.b bVar) {
                io.b.e.a.b.c(this, bVar);
            }

            @Override // io.b.i
            public void a_(R r) {
                this.f17142a.a_(r);
            }

            @Override // io.b.i
            public void a(Throwable th) {
                a<?, R> aVar = this.f17143b;
                if (aVar.f17141d.a(th)) {
                    if (!aVar.f) {
                        aVar.h.a();
                    }
                    aVar.i = false;
                    aVar.b();
                    return;
                }
                io.b.g.a.a(th);
            }

            @Override // io.b.i
            public void U_() {
                a<?, R> aVar = this.f17143b;
                aVar.i = false;
                aVar.b();
            }

            void b() {
                io.b.e.a.b.a(this);
            }
        }
    }
}
