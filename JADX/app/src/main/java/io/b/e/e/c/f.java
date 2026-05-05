package io.b.e.e.c;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class f<T> extends io.b.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends T> f17169a;

    public f(Iterable<? extends T> iterable) {
        this.f17169a = iterable;
    }

    @Override // io.b.g
    public void b(io.b.i<? super T> iVar) {
        try {
            Iterator<? extends T> it = this.f17169a.iterator();
            try {
                if (!it.hasNext()) {
                    io.b.e.a.c.a((io.b.i<?>) iVar);
                    return;
                }
                a aVar = new a(iVar, it);
                iVar.a(aVar);
                if (aVar.f17173d) {
                    return;
                }
                aVar.e();
            } catch (Throwable th) {
                io.b.c.b.b(th);
                io.b.e.a.c.a(th, iVar);
            }
        } catch (Throwable th2) {
            io.b.c.b.b(th2);
            io.b.e.a.c.a(th2, iVar);
        }
    }

    static final class a<T> extends io.b.e.d.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super T> f17170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<? extends T> f17171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f17172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f17173d;
        boolean e;
        boolean f;

        a(io.b.i<? super T> iVar, Iterator<? extends T> it) {
            this.f17170a = iVar;
            this.f17171b = it;
        }

        void e() {
            while (!f()) {
                try {
                    this.f17170a.a_(io.b.e.b.b.a((Object) this.f17171b.next(), "The iterator returned a null value"));
                    if (f()) {
                        return;
                    }
                    try {
                        if (!this.f17171b.hasNext()) {
                            if (f()) {
                                return;
                            }
                            this.f17170a.U_();
                            return;
                        }
                    } catch (Throwable th) {
                        io.b.c.b.b(th);
                        this.f17170a.a(th);
                        return;
                    }
                } catch (Throwable th2) {
                    io.b.c.b.b(th2);
                    this.f17170a.a(th2);
                    return;
                }
            }
        }

        @Override // io.b.e.c.b
        public int a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.f17173d = true;
            return 1;
        }

        @Override // io.b.e.c.e
        public T b() {
            if (this.e) {
                return null;
            }
            if (this.f) {
                if (!this.f17171b.hasNext()) {
                    this.e = true;
                    return null;
                }
            } else {
                this.f = true;
            }
            return (T) io.b.e.b.b.a((Object) this.f17171b.next(), "The iterator returned a null value");
        }

        @Override // io.b.e.c.e
        public boolean c() {
            return this.e;
        }

        @Override // io.b.e.c.e
        public void d() {
            this.e = true;
        }

        @Override // io.b.b.b
        public void a() {
            this.f17172c = true;
        }

        public boolean f() {
            return this.f17172c;
        }
    }
}
