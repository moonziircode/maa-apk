package com.google.android.gms.f.d;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class eg extends AbstractList<String> implements ca, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ca f5545a;

    public eg(ca caVar) {
        this.f5545a = caVar;
    }

    @Override // com.google.android.gms.f.d.ca
    public final Object b(int i) {
        return this.f5545a.b(i);
    }

    @Override // com.google.android.gms.f.d.ca
    public final List<?> d() {
        return this.f5545a.d();
    }

    @Override // com.google.android.gms.f.d.ca
    public final ca e() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return (String) this.f5545a.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new ei(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new eh(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5545a.size();
    }
}
