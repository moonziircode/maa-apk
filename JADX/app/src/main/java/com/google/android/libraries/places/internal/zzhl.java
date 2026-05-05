package com.google.android.libraries.places.internal;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzhl<E> extends zzhm<E> implements ListIterator<E> {
    protected zzhl() {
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
