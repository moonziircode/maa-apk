package com.google.android.datatransport.runtime.a.a;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> implements javax.a.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f4699a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f4700b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile javax.a.a<T> f4701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Object f4702d = f4700b;

    private a(javax.a.a<T> aVar) {
        if (!f4699a && aVar == null) {
            throw new AssertionError();
        }
        this.f4701c = aVar;
    }

    @Override // javax.a.a
    public T d() {
        T tD = (T) this.f4702d;
        Object obj = f4700b;
        if (tD == obj) {
            synchronized (this) {
                tD = (T) this.f4702d;
                if (tD == obj) {
                    tD = this.f4701c.d();
                    this.f4702d = a(this.f4702d, tD);
                    this.f4701c = null;
                }
            }
        }
        return tD;
    }

    public static Object a(Object obj, Object obj2) {
        if (!((obj == f4700b || (obj instanceof d)) ? false : true) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public static <P extends javax.a.a<T>, T> javax.a.a<T> a(P p) {
        e.a(p);
        return p instanceof a ? p : new a(p);
    }
}
