package rx;

/* JADX INFO: loaded from: classes2.dex */
public class d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a<T> f18442a;

    public interface a<T> extends rx.b.b<i<? super T>> {
    }

    public interface b<R, T> extends rx.b.d<i<? super R>, i<? super T>> {
    }

    protected d(a<T> aVar) {
        this.f18442a = aVar;
    }

    public static <T> d<T> a(a<T> aVar) {
        return new d<>(rx.e.c.a(aVar));
    }

    public final <R> d<R> a(b<? extends R, ? super T> bVar) {
        return a(new rx.c.a.d(this.f18442a, bVar));
    }

    public final <R> d<R> a(rx.b.d<? super T, ? extends R> dVar) {
        return a(new rx.c.a.e(this, dVar));
    }

    public final d<T> a() {
        return (d<T>) a((b) rx.c.a.f.a());
    }

    public final j a(i<? super T> iVar) {
        try {
            iVar.c();
            rx.e.c.a(this, this.f18442a).a(iVar);
            return rx.e.c.a(iVar);
        } catch (Throwable th) {
            rx.a.b.a(th);
            try {
                iVar.a(rx.e.c.c(th));
                return rx.g.d.a();
            } catch (Throwable th2) {
                rx.a.b.a(th2);
                rx.a.e eVar = new rx.a.e("Error occurred attempting to subscribe [" + th.getMessage() + "] and then again while trying to pass to onError.", th2);
                rx.e.c.c(eVar);
                throw eVar;
            }
        }
    }
}
