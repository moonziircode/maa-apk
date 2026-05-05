package rx.c.a;

import rx.d;

/* JADX INFO: loaded from: classes2.dex */
public final class d<T, R> implements d.a<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d.a<T> f18338a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d.b<? extends R, ? super T> f18339b;

    public d(d.a<T> aVar, d.b<? extends R, ? super T> bVar) {
        this.f18338a = aVar;
        this.f18339b = bVar;
    }

    @Override // rx.b.b
    public void a(rx.i<? super R> iVar) {
        try {
            rx.i<? super T> iVarA = rx.e.c.a(this.f18339b).a(iVar);
            try {
                iVarA.c();
                this.f18338a.a(iVarA);
            } catch (Throwable th) {
                rx.a.b.a(th);
                iVarA.a(th);
            }
        } catch (Throwable th2) {
            rx.a.b.a(th2);
            iVar.a(th2);
        }
    }
}
