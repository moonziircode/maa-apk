package com.google.android.gms.f.d;

import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class du<K, V> implements Comparable<du>, Map.Entry<K, V> {

    /* JADX INFO: Incorrect field signature: TK; */
    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparable f5531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f5532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ dn f5533c;

    /* JADX WARN: Multi-variable type inference failed */
    du(dn dnVar, K k, V v) {
        this.f5533c = dnVar;
        this.f5531a = k;
        this.f5532b = v;
    }

    du(dn dnVar, Map.Entry<K, V> entry) {
        this(dnVar, (Comparable) entry.getKey(), entry.getValue());
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(du duVar) {
        return ((Comparable) getKey()).compareTo((Comparable) duVar.getKey());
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
        return a(this.f5531a, entry.getKey()) && a(this.f5532b, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f5531a;
    }

    @Override // java.util.Map.Entry
    public final V getValue() {
        return this.f5532b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f5531a;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        V v = this.f5532b;
        return iHashCode ^ (v != null ? v.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final V setValue(V v) {
        this.f5533c.f();
        V v2 = this.f5532b;
        this.f5532b = v;
        return v2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f5531a);
        String strValueOf2 = String.valueOf(this.f5532b);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 1 + String.valueOf(strValueOf2).length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }
}
