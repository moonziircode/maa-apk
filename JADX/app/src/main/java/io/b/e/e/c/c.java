package io.b.e.e.c;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> extends io.b.e.e.c.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.b.d.d<? super T> f17150b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.b.d.d<? super Throwable> f17151c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.b.d.a f17152d;
    final io.b.d.a e;

    public c(io.b.h<T> hVar, io.b.d.d<? super T> dVar, io.b.d.d<? super Throwable> dVar2, io.b.d.a aVar, io.b.d.a aVar2) {
        super(hVar);
        this.f17150b = dVar;
        this.f17151c = dVar2;
        this.f17152d = aVar;
        this.e = aVar2;
    }

    @Override // io.b.g
    public void b(io.b.i<? super T> iVar) {
        this.f17134a.a(new a(iVar, this.f17150b, this.f17151c, this.f17152d, this.e));
    }

    static final class a<T> implements io.b.b.b, io.b.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super T> f17153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.d.d<? super T> f17154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.b.d.d<? super Throwable> f17155c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.b.d.a f17156d;
        final io.b.d.a e;
        io.b.b.b f;
        boolean g;

        a(io.b.i<? super T> iVar, io.b.d.d<? super T> dVar, io.b.d.d<? super Throwable> dVar2, io.b.d.a aVar, io.b.d.a aVar2) {
            this.f17153a = iVar;
            this.f17154b = dVar;
            this.f17155c = dVar2;
            this.f17156d = aVar;
            this.e = aVar2;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.a(this.f, bVar)) {
                this.f = bVar;
                this.f17153a.a(this);
            }
        }

        @Override // io.b.b.b
        public void a() {
            this.f.a();
        }

        @Override // io.b.i
        public void a_(T t) {
            if (this.g) {
                return;
            }
            try {
                this.f17154b.a(t);
                this.f17153a.a_(t);
            } catch (Throwable th) {
                io.b.c.b.b(th);
                this.f.a();
                a(th);
            }
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.g) {
                io.b.g.a.a(th);
                return;
            }
            this.g = true;
            try {
                this.f17155c.a(th);
            } catch (Throwable th2) {
                io.b.c.b.b(th2);
                th = new io.b.c.a(th, th2);
            }
            this.f17153a.a(th);
            try {
                this.e.a();
            } catch (Throwable th3) {
                io.b.c.b.b(th3);
                io.b.g.a.a(th3);
            }
        }

        @Override // io.b.i
        public void U_() {
            if (this.g) {
                return;
            }
            try {
                this.f17156d.a();
                this.g = true;
                this.f17153a.U_();
                try {
                    this.e.a();
                } catch (Throwable th) {
                    io.b.c.b.b(th);
                    io.b.g.a.a(th);
                }
            } catch (Throwable th2) {
                io.b.c.b.b(th2);
                a(th2);
            }
        }
    }
}
