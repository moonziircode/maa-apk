package com.google.android.gms.f.l;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class by<F, T> implements Iterator<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<? extends F> f6418a;

    by(Iterator<? extends F> it) {
        Objects.requireNonNull(it);
        this.f6418a = it;
    }

    abstract T a(F f);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6418a.hasNext();
    }

    @Override // java.util.Iterator
    public final T next() {
        return a(this.f6418a.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f6418a.remove();
    }
}
