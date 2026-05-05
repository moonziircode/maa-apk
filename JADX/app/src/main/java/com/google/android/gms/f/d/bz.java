package com.google.android.gms.f.d;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class bz extends w<String> implements ca, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bz f5467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ca f5468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f5469c;

    static {
        bz bzVar = new bz();
        f5467a = bzVar;
        bzVar.b();
        f5468b = bzVar;
    }

    public bz() {
        this(10);
    }

    public bz(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private bz(ArrayList<Object> arrayList) {
        this.f5469c = arrayList;
    }

    private static String a(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof ad ? ((ad) obj).b() : bl.b((byte[]) obj);
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq a(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f5469c);
        return new bz((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.f.d.w, com.google.android.gms.f.d.bq
    public final /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        c();
        this.f5469c.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        c();
        if (collection instanceof ca) {
            collection = ((ca) collection).d();
        }
        boolean zAddAll = this.f5469c.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.android.gms.f.d.ca
    public final Object b(int i) {
        return this.f5469c.get(i);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        c();
        this.f5469c.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.ca
    public final List<?> d() {
        return Collections.unmodifiableList(this.f5469c);
    }

    @Override // com.google.android.gms.f.d.ca
    public final ca e() {
        return a() ? new eg(this) : this;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        Object obj = this.f5469c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ad) {
            ad adVar = (ad) obj;
            String strB = adVar.b();
            if (adVar.c()) {
                this.f5469c.set(i, strB);
            }
            return strB;
        }
        byte[] bArr = (byte[]) obj;
        String strB2 = bl.b(bArr);
        if (bl.a(bArr)) {
            this.f5469c.set(i, strB2);
        }
        return strB2;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        Object objRemove = this.f5469c.remove(i);
        this.modCount++;
        return a(objRemove);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        c();
        return a(this.f5469c.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5469c.size();
    }
}
