package androidx.navigation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final u f2815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f2818d;

    h(u<?> uVar, boolean z, Object obj, boolean z2) {
        if (!uVar.a() && z) {
            throw new IllegalArgumentException(uVar.b() + " does not allow nullable values");
        }
        if (!z && z2 && obj == null) {
            throw new IllegalArgumentException("Argument with type " + uVar.b() + " has null value but is not nullable.");
        }
        this.f2815a = uVar;
        this.f2816b = z;
        this.f2818d = obj;
        this.f2817c = z2;
    }

    public boolean a() {
        return this.f2817c;
    }

    public u<?> b() {
        return this.f2815a;
    }

    void a(String str, Bundle bundle) {
        if (this.f2817c) {
            this.f2815a.a(bundle, str, this.f2818d);
        }
    }

    boolean b(String str, Bundle bundle) {
        if (!this.f2816b && bundle.containsKey(str) && bundle.get(str) == null) {
            return false;
        }
        try {
            this.f2815a.a(bundle, str);
            return true;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        if (this.f2816b != hVar.f2816b || this.f2817c != hVar.f2817c || !this.f2815a.equals(hVar.f2815a)) {
            return false;
        }
        Object obj2 = this.f2818d;
        Object obj3 = hVar.f2818d;
        return obj2 != null ? obj2.equals(obj3) : obj3 == null;
    }

    public int hashCode() {
        int iHashCode = ((((this.f2815a.hashCode() * 31) + (this.f2816b ? 1 : 0)) * 31) + (this.f2817c ? 1 : 0)) * 31;
        Object obj = this.f2818d;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private u<?> f2819a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f2821c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2820b = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2822d = false;

        public a a(u<?> uVar) {
            this.f2819a = uVar;
            return this;
        }

        public a a(boolean z) {
            this.f2820b = z;
            return this;
        }

        public a a(Object obj) {
            this.f2821c = obj;
            this.f2822d = true;
            return this;
        }

        public h a() {
            if (this.f2819a == null) {
                this.f2819a = u.a(this.f2821c);
            }
            return new h(this.f2819a, this.f2820b, this.f2821c, this.f2822d);
        }
    }
}
