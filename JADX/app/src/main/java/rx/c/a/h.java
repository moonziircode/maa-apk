package rx.c.a;

import rx.Single;
import rx.c.a.g;
import rx.d;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class h<T, R> implements Single.a<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Single.a<T> f18357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d.b<? extends R, ? super T> f18358b;

    @Override // rx.b.b
    public void a(rx.h<? super R> hVar) {
        g.a aVar = new g.a(hVar);
        hVar.a((j) aVar);
        try {
            rx.i<? super T> iVarA = rx.e.c.b(this.f18358b).a(aVar);
            rx.h hVarA = a((rx.i) iVarA);
            iVarA.c();
            this.f18357a.a(hVarA);
        } catch (Throwable th) {
            rx.a.b.a(th, hVar);
        }
    }

    public static <T> rx.h<T> a(rx.i<T> iVar) {
        a aVar = new a(iVar);
        iVar.a(aVar);
        return aVar;
    }

    static final class a<T> extends rx.h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rx.i<? super T> f18359a;

        a(rx.i<? super T> iVar) {
            this.f18359a = iVar;
        }

        @Override // rx.h
        public void a(T t) {
            this.f18359a.a(new rx.c.b.a(this.f18359a, t));
        }

        @Override // rx.h
        public void a(Throwable th) {
            this.f18359a.a(th);
        }
    }
}
