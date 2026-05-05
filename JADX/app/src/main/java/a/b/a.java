package a.b;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements javax.a.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f7a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f8b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile javax.a.a<T> f9c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f10d = f8b;

    private a(javax.a.a<T> aVar) {
        if (!f7a && aVar == null) {
            throw new AssertionError();
        }
        this.f9c = aVar;
    }

    @Override // javax.a.a
    public T d() {
        T tD = (T) this.f10d;
        Object obj = f8b;
        if (tD == obj) {
            synchronized (this) {
                tD = (T) this.f10d;
                if (tD == obj) {
                    tD = this.f9c.d();
                    this.f10d = a(this.f10d, tD);
                    this.f9c = null;
                }
            }
        }
        return tD;
    }

    public static Object a(Object obj, Object obj2) {
        if (!((obj == f8b || (obj instanceof c)) ? false : true) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <P extends javax.a.a<T>, T> javax.a.a<T> a(P p) {
        d.a(p);
        return p instanceof a ? p : new a(p);
    }
}
