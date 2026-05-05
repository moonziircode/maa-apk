package com.google.android.gms.f.l;

import java.util.AbstractSet;
import java.util.Collection;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class bv<E> extends AbstractSet<E> {
    bv() {
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        return bw.a(this, collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        Objects.requireNonNull(collection);
        return super.retainAll(collection);
    }
}
