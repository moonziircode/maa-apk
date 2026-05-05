package com.google.b;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public class af extends c<String> implements ag, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ag f8933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final af f8934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Object> f8935c;

    @Override // com.google.b.c, com.google.b.aa.j
    public /* bridge */ /* synthetic */ boolean a() {
        return super.a();
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    static {
        af afVar = new af();
        f8934b = afVar;
        afVar.b();
        f8933a = afVar;
    }

    public af() {
        this(10);
    }

    public af(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    private af(ArrayList<Object> arrayList) {
        this.f8935c = arrayList;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public af e(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f8935c);
        return new af((ArrayList<Object>) arrayList);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i) {
        Object obj = this.f8935c.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String strD = hVar.d();
            if (hVar.e()) {
                this.f8935c.set(i, strD);
            }
            return strD;
        }
        byte[] bArr = (byte[]) obj;
        String strB = aa.b(bArr);
        if (aa.a(bArr)) {
            this.f8935c.set(i, strB);
        }
        return strB;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8935c.size();
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String set(int i, String str) {
        c();
        return a(this.f8935c.set(i, str));
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, String str) {
        c();
        this.f8935c.add(i, str);
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends String> collection) {
        c();
        if (collection instanceof ag) {
            collection = ((ag) collection).d();
        }
        boolean zAddAll = this.f8935c.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String remove(int i) {
        c();
        Object objRemove = this.f8935c.remove(i);
        this.modCount++;
        return a(objRemove);
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        c();
        this.f8935c.clear();
        this.modCount++;
    }

    @Override // com.google.b.ag
    public void a(h hVar) {
        c();
        this.f8935c.add(hVar);
        this.modCount++;
    }

    @Override // com.google.b.ag
    public Object d(int i) {
        return this.f8935c.get(i);
    }

    private static String a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            return ((h) obj).d();
        }
        return aa.b((byte[]) obj);
    }

    @Override // com.google.b.ag
    public List<?> d() {
        return Collections.unmodifiableList(this.f8935c);
    }

    @Override // com.google.b.ag
    public ag e() {
        return a() ? new bs(this) : this;
    }
}
