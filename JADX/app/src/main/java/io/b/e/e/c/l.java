package io.b.e.e.c;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class l<T> extends io.b.e.e.c.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.b.j f17191b;

    public l(io.b.h<T> hVar, io.b.j jVar) {
        super(hVar);
        this.f17191b = jVar;
    }

    @Override // io.b.g
    public void b(io.b.i<? super T> iVar) {
        a aVar = new a(iVar);
        iVar.a(aVar);
        aVar.b(this.f17191b.a(new b(aVar)));
    }

    static final class a<T> extends AtomicReference<io.b.b.b> implements io.b.b.b, io.b.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super T> f17192a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.b.b.b> f17193b = new AtomicReference<>();

        a(io.b.i<? super T> iVar) {
            this.f17192a = iVar;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            io.b.e.a.b.b(this.f17193b, bVar);
        }

        @Override // io.b.i
        public void a_(T t) {
            this.f17192a.a_(t);
        }

        @Override // io.b.i
        public void a(Throwable th) {
            this.f17192a.a(th);
        }

        @Override // io.b.i
        public void U_() {
            this.f17192a.U_();
        }

        @Override // io.b.b.b
        public void a() {
            io.b.e.a.b.a(this.f17193b);
            io.b.e.a.b.a(this);
        }

        void b(io.b.b.b bVar) {
            io.b.e.a.b.b(this, bVar);
        }
    }

    final class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<T> f17195b;

        b(a<T> aVar) {
            this.f17195b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            l.this.f17134a.a(this.f17195b);
        }
    }
}
