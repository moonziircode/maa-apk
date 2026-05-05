package rx;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h<T> implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rx.c.e.d f18477a = new rx.c.e.d();

    public abstract void a(T t);

    public abstract void a(Throwable th);

    public final void a(j jVar) {
        this.f18477a.a(jVar);
    }

    @Override // rx.j
    public final void ag_() {
        this.f18477a.ag_();
    }

    @Override // rx.j
    public final boolean b() {
        return this.f18477a.b();
    }
}
