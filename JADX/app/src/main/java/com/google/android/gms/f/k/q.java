package com.google.android.gms.f.k;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class q<E> extends p<E> implements ListIterator<E> {
    protected q() {
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void add(E e) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    @Deprecated
    public final void set(E e) {
        throw new UnsupportedOperationException();
    }
}
