package com.google.android.gms.f.k;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class c<E> extends q<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6335b;

    protected c(int i, int i2) {
        ay.b(i2, i, "index");
        this.f6334a = i;
        this.f6335b = i2;
    }

    protected abstract E a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6335b < this.f6334a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6335b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f6335b;
        this.f6335b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6335b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f6335b - 1;
        this.f6335b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6335b - 1;
    }
}
