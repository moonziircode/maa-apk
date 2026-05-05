package com.google.android.gms.f.j;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class gy<T> implements gx, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final gx<T> f5991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f5992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    transient T f5993c;

    gy(gx<T> gxVar) {
        Objects.requireNonNull(gxVar);
        this.f5991a = gxVar;
    }

    @Override // com.google.android.gms.f.j.gx
    public final T a() {
        if (!this.f5992b) {
            synchronized (this) {
                if (!this.f5992b) {
                    T tA = this.f5991a.a();
                    this.f5993c = tA;
                    this.f5992b = true;
                    return tA;
                }
            }
        }
        return this.f5993c;
    }

    public final String toString() {
        Object string;
        if (this.f5992b) {
            String strValueOf = String.valueOf(this.f5993c);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 25);
            sb.append("<supplier that returned ");
            sb.append(strValueOf);
            sb.append(">");
            string = sb.toString();
        } else {
            string = this.f5991a;
        }
        String strValueOf2 = String.valueOf(string);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf2).length() + 19);
        sb2.append("Suppliers.memoize(");
        sb2.append(strValueOf2);
        sb2.append(")");
        return sb2.toString();
    }
}
