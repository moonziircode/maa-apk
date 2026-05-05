package rx.c.a;

import rx.d;

/* JADX INFO: loaded from: classes2.dex */
public final class e<T, R> implements d.a<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final rx.d<T> f18340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final rx.b.d<? super T, ? extends R> f18341b;

    public e(rx.d<T> dVar, rx.b.d<? super T, ? extends R> dVar2) {
        this.f18340a = dVar;
        this.f18341b = dVar2;
    }

    @Override // rx.b.b
    public void a(rx.i<? super R> iVar) {
        a aVar = new a(iVar, this.f18341b);
        iVar.a(aVar);
        this.f18340a.a(aVar);
    }

    static final class a<T, R> extends rx.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rx.i<? super R> f18342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final rx.b.d<? super T, ? extends R> f18343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f18344c;

        public a(rx.i<? super R> iVar, rx.b.d<? super T, ? extends R> dVar) {
            this.f18342a = iVar;
            this.f18343b = dVar;
        }

        @Override // rx.e
        public void b(T t) {
            try {
                this.f18342a.b(this.f18343b.a(t));
            } catch (Throwable th) {
                rx.a.b.a(th);
                ag_();
                a(rx.a.g.a(th, t));
            }
        }

        @Override // rx.e
        public void a(Throwable th) {
            if (this.f18344c) {
                rx.e.c.a(th);
            } else {
                this.f18344c = true;
                this.f18342a.a(th);
            }
        }

        @Override // rx.e
        public void ah_() {
            if (this.f18344c) {
                return;
            }
            this.f18342a.ah_();
        }

        @Override // rx.i
        public void a(rx.f fVar) {
            this.f18342a.a(fVar);
        }
    }
}
