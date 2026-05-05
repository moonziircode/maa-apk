package com.google.android.gms.f.j;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class ll implements ListIterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListIterator<String> f6138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f6139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ln f6140c;

    ll(ln lnVar, int i) {
        this.f6140c = lnVar;
        this.f6139b = i;
        this.f6138a = lnVar.f6143a.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(String str) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f6138a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6138a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return this.f6138a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6138a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ String previous() {
        return this.f6138a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6138a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(String str) {
        throw new UnsupportedOperationException();
    }
}
