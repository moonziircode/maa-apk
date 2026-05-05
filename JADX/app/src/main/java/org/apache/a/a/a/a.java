package org.apache.a.a.a;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<I, O> implements Iterator<O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<I> f18204a;

    protected a(Iterator<I> it) {
        Objects.requireNonNull(it, "Iterator must not be null");
        this.f18204a = it;
    }

    protected Iterator<I> a() {
        return this.f18204a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f18204a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f18204a.remove();
    }
}
