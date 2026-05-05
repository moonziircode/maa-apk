package rx.c.a;

import rx.Single;
import rx.c.a.h;
import rx.d;

/* JADX INFO: loaded from: classes2.dex */
public final class i<T> implements d.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Single.a<T> f18360a;

    public i(Single.a<T> aVar) {
        this.f18360a = aVar;
    }

    @Override // rx.b.b
    public void a(rx.i<? super T> iVar) {
        h.a aVar = new h.a(iVar);
        iVar.a(aVar);
        this.f18360a.a(aVar);
    }
}
