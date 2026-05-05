package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class r implements Iterator<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<String> f8180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f8181b;

    r(s sVar) {
        this.f8181b = sVar;
        this.f8180a = sVar.f8182a.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return this.f8180a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f8180a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
