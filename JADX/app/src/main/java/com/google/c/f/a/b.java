package com.google.c.f.a;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9331b;

    public b(int i, int i2) {
        this.f9330a = i;
        this.f9331b = i2;
    }

    public final int a() {
        return this.f9330a;
    }

    public final int b() {
        return this.f9331b;
    }

    public final String toString() {
        return this.f9330a + "(" + this.f9331b + ')';
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f9330a == bVar.f9330a && this.f9331b == bVar.f9331b;
    }

    public final int hashCode() {
        return this.f9330a ^ this.f9331b;
    }
}
