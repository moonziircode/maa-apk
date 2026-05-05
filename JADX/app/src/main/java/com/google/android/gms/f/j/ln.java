package com.google.android.gms.f.j;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class ln extends AbstractList<String> implements jm, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jm f6143a;

    public ln(jm jmVar) {
        this.f6143a = jmVar;
    }

    @Override // com.google.android.gms.f.j.jm
    public final void a(hu huVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.f.j.jm
    public final Object b(int i) {
        return this.f6143a.b(i);
    }

    @Override // com.google.android.gms.f.j.jm
    public final jm d() {
        return this;
    }

    @Override // com.google.android.gms.f.j.jm
    public final List<?> e() {
        return this.f6143a.e();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return ((jl) this.f6143a).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<String> iterator() {
        return new lm(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<String> listIterator(int i) {
        return new ll(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6143a.size();
    }
}
