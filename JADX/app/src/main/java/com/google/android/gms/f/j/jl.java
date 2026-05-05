package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class jl extends he<String> implements jm, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final jm f6077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final jl f6078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f6079c;

    static {
        jl jlVar = new jl(10);
        f6078b = jlVar;
        jlVar.b();
        f6077a = jlVar;
    }

    public jl() {
        this(10);
    }

    private static String a(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof hu ? ((hu) obj).b(jf.f6066a) : jf.b((byte[]) obj);
    }

    @Override // com.google.android.gms.f.j.je
    public final /* synthetic */ je a(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f6079c);
        return new jl((ArrayList<Object>) arrayList);
    }

    @Override // com.google.android.gms.f.j.jm
    public final void a(hu huVar) {
        a();
        this.f6079c.add(huVar);
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a();
        this.f6079c.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection<? extends String> collection) {
        a();
        if (collection instanceof jm) {
            collection = ((jm) collection).e();
        }
        boolean zAddAll = this.f6079c.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.f.j.jm
    public final Object b(int i) {
        return this.f6079c.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.f6079c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof hu) {
            hu huVar = (hu) obj;
            String strB = huVar.b(jf.f6066a);
            if (huVar.c()) {
                this.f6079c.set(i, strB);
            }
            return strB;
        }
        byte[] bArr = (byte[]) obj;
        String strB2 = jf.b(bArr);
        if (jf.c(bArr)) {
            this.f6079c.set(i, strB2);
        }
        return strB2;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f6079c.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.jm
    public final jm d() {
        return c() ? new ln(this) : this;
    }

    @Override // com.google.android.gms.f.j.jm
    public final List<?> e() {
        return Collections.unmodifiableList(this.f6079c);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        Object objRemove = this.f6079c.remove(i);
        this.modCount++;
        return a(objRemove);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        a();
        return a(this.f6079c.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6079c.size();
    }

    public jl(int i) {
        this.f6079c = new ArrayList(i);
    }

    private jl(ArrayList<Object> arrayList) {
        this.f6079c = arrayList;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }
}
