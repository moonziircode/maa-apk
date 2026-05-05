package com.google.android.gms.f.j;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class kx implements Comparable<kx>, Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ le f6120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparable f6121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f6122c;

    kx(le leVar, Comparable comparable, Object obj) {
        this.f6120a = leVar;
        this.f6121b = comparable;
        this.f6122c = obj;
    }

    private static final boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public final Comparable a() {
        return this.f6121b;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(kx kxVar) {
        return this.f6121b.compareTo(kxVar.f6121b);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return a(this.f6121b, entry.getKey()) && a(this.f6122c, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* bridge */ /* synthetic */ Object getKey() {
        return this.f6121b;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f6122c;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f6121b;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f6122c;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f6120a.f();
        Object obj2 = this.f6122c;
        this.f6122c = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f6121b);
        String strValueOf2 = String.valueOf(this.f6122c);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
