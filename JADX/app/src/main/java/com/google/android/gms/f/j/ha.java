package com.google.android.gms.f.j;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class ha<T> implements gx, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final T f5999a;

    ha(T t) {
        this.f5999a = t;
    }

    @Override // com.google.android.gms.f.j.gx
    public final T a() {
        return this.f5999a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ha)) {
            return false;
        }
        T t = this.f5999a;
        T t2 = ((ha) obj).f5999a;
        return t == t2 || t.equals(t2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f5999a});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5999a);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 22);
        sb.append("Suppliers.ofInstance(");
        sb.append(strValueOf);
        sb.append(")");
        return sb.toString();
    }
}
