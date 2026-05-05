package com.google.firebase.components;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<?> f9606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9608c;

    private i(Class<?> cls, int i, int i2) {
        this.f9606a = (Class) r.a(cls, "Null dependency anInterface.");
        this.f9607b = i;
        this.f9608c = i2;
    }

    @Deprecated
    public static i a(Class<?> cls) {
        return new i(cls, 0, 0);
    }

    public static i b(Class<?> cls) {
        return new i(cls, 0, 2);
    }

    public static i c(Class<?> cls) {
        return new i(cls, 1, 0);
    }

    public static i d(Class<?> cls) {
        return new i(cls, 2, 0);
    }

    public static i e(Class<?> cls) {
        return new i(cls, 0, 1);
    }

    public static i f(Class<?> cls) {
        return new i(cls, 1, 1);
    }

    public Class<?> a() {
        return this.f9606a;
    }

    public boolean b() {
        return this.f9607b == 1;
    }

    public boolean c() {
        return this.f9607b == 2;
    }

    public boolean d() {
        return this.f9608c == 0;
    }

    public boolean e() {
        return this.f9608c == 2;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f9606a == iVar.f9606a && this.f9607b == iVar.f9607b && this.f9608c == iVar.f9608c;
    }

    public int hashCode() {
        return ((((this.f9606a.hashCode() ^ 1000003) * 1000003) ^ this.f9607b) * 1000003) ^ this.f9608c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f9606a);
        sb.append(", type=");
        int i = this.f9607b;
        sb.append(i == 1 ? "required" : i == 0 ? "optional" : "set");
        sb.append(", injection=");
        sb.append(a(this.f9608c));
        sb.append("}");
        return sb.toString();
    }

    private static String a(int i) {
        if (i == 0) {
            return "direct";
        }
        if (i == 1) {
            return "provider";
        }
        if (i == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i);
    }
}
