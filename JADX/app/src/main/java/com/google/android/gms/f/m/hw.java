package com.google.android.gms.f.m;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class hw<E> extends hr<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient E f7358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f7359b;

    hw(E e) {
        Objects.requireNonNull(e);
        this.f7358a = e;
    }

    @Override // com.google.android.gms.f.m.hm
    final int a(Object[] objArr, int i) {
        objArr[0] = this.f7358a;
        return 1;
    }

    @Override // com.google.android.gms.f.m.hr, com.google.android.gms.f.m.hm
    /* JADX INFO: renamed from: a */
    public final hx<E> iterator() {
        return new hs(this.f7358a);
    }

    @Override // com.google.android.gms.f.m.hm, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f7358a.equals(obj);
    }

    @Override // com.google.android.gms.f.m.hr
    final boolean e() {
        return this.f7359b != 0;
    }

    @Override // com.google.android.gms.f.m.hr
    final hq<E> g() {
        return hq.a(this.f7358a);
    }

    @Override // com.google.android.gms.f.m.hr, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f7359b;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f7358a.hashCode();
        this.f7359b = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.f.m.hr, com.google.android.gms.f.m.hm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new hs(this.f7358a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f7358a.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    hw(E e, int i) {
        this.f7358a = e;
        this.f7359b = i;
    }
}
