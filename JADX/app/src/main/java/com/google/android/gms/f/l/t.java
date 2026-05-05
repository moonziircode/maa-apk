package com.google.android.gms.f.l;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
abstract class t<E> extends ca<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6954b;

    protected t(int i, int i2) {
        r.b(i2, i, "index");
        this.f6953a = i;
        this.f6954b = i2;
    }

    protected abstract E a(int i);

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.f6954b < this.f6953a;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f6954b > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.f6954b;
        this.f6954b = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f6954b;
    }

    @Override // java.util.ListIterator
    public final E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.f6954b - 1;
        this.f6954b = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f6954b - 1;
    }
}
