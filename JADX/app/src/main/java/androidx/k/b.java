package androidx.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<T> extends j {
    @Override // androidx.k.j
    protected abstract String a();

    protected abstract void a(androidx.m.a.f fVar, T t);

    public b(f fVar) {
        super(fVar);
    }

    public final int a(T t) {
        androidx.m.a.f fVarC = c();
        try {
            a(fVarC, t);
            return fVarC.executeUpdateDelete();
        } finally {
            a(fVarC);
        }
    }
}
