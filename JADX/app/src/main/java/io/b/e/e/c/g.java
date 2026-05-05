package io.b.e.e.c;

/* JADX INFO: loaded from: classes2.dex */
public final class g<T> extends io.b.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.b.h<T> f17174a;

    public g(io.b.h<T> hVar) {
        this.f17174a = hVar;
    }

    @Override // io.b.b
    public void b(io.b.c cVar) {
        this.f17174a.a(new a(cVar));
    }

    static final class a<T> implements io.b.b.b, io.b.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.c f17175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.b.b.b f17176b;

        @Override // io.b.i
        public void a_(T t) {
        }

        a(io.b.c cVar) {
            this.f17175a = cVar;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            this.f17176b = bVar;
            this.f17175a.a(this);
        }

        @Override // io.b.i
        public void a(Throwable th) {
            this.f17175a.a(th);
        }

        @Override // io.b.i
        public void U_() {
            this.f17175a.U_();
        }

        @Override // io.b.b.b
        public void a() {
            this.f17176b.a();
        }
    }
}
