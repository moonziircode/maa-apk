package com.google.android.gms.f.j;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class gz<T> implements gx<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile gx<T> f5994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f5995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f5996c;

    gz(gx<T> gxVar) {
        Objects.requireNonNull(gxVar);
        this.f5994a = gxVar;
    }

    @Override // com.google.android.gms.f.j.gx
    public final T a() {
        if (!this.f5995b) {
            synchronized (this) {
                if (!this.f5995b) {
                    gx<T> gxVar = this.f5994a;
                    gxVar.getClass();
                    T tA = gxVar.a();
                    this.f5996c = tA;
                    this.f5995b = true;
                    this.f5994a = null;
                    return tA;
                }
            }
        }
        return this.f5996c;
    }

    public final String toString() {
        Object string = this.f5994a;
        if (string == null) {
            String strValueOf = String.valueOf(this.f5996c);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
