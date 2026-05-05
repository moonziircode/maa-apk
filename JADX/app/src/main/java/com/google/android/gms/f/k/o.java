package com.google.android.gms.f.k;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class o<E> extends j<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient E f6352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f6353b;

    o(E e) {
        Objects.requireNonNull(e);
        this.f6352a = e;
    }

    @Override // com.google.android.gms.f.k.f
    final int a(Object[] objArr, int i) {
        objArr[0] = this.f6352a;
        return 1;
    }

    @Override // com.google.android.gms.f.k.j, com.google.android.gms.f.k.f
    /* JADX INFO: renamed from: a */
    public final p<E> iterator() {
        return new k(this.f6352a);
    }

    @Override // com.google.android.gms.f.k.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6352a.equals(obj);
    }

    @Override // com.google.android.gms.f.k.j
    final boolean e() {
        return this.f6353b != 0;
    }

    @Override // com.google.android.gms.f.k.j
    final i<E> g() {
        return i.a(this.f6352a);
    }

    @Override // com.google.android.gms.f.k.j, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f6353b;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f6352a.hashCode();
        this.f6353b = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.f.k.j, com.google.android.gms.f.k.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new k(this.f6352a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f6352a.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    o(E e, int i) {
        this.f6352a = e;
        this.f6353b = i;
    }
}
