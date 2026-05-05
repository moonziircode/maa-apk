package com.google.android.gms.f.d;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class dg<E> extends w<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final dg<Object> f5506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<E> f5507b;

    static {
        dg<Object> dgVar = new dg<>();
        f5506a = dgVar;
        dgVar.b();
    }

    dg() {
        this(new ArrayList(10));
    }

    private dg(List<E> list) {
        this.f5507b = list;
    }

    public static <E> dg<E> d() {
        return (dg<E>) f5506a;
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq a(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f5507b);
        return new dg(arrayList);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        c();
        this.f5507b.add(i, e);
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        return this.f5507b.get(i);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        c();
        E eRemove = this.f5507b.remove(i);
        this.modCount++;
        return eRemove;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        c();
        E e2 = this.f5507b.set(i, e);
        this.modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5507b.size();
    }
}
