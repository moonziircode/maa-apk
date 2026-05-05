package com.google.android.gms.f.d;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class ei implements Iterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<String> f5549a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ eg f5550b;

    ei(eg egVar) {
        this.f5550b = egVar;
        this.f5549a = egVar.f5545a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5549a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ String next() {
        return this.f5549a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
