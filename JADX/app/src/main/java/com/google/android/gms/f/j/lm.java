package com.google.android.gms.f.j;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class lm implements Iterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<String> f6141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ln f6142b;

    lm(ln lnVar) {
        this.f6142b = lnVar;
        this.f6141a = lnVar.f6143a.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6141a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ String next() {
        return this.f6141a.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
