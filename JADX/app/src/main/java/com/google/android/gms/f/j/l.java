package com.google.android.gms.f.j;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class l implements Iterator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f6124a;

    l(Iterator it) {
        this.f6124a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6124a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ q next() {
        return new u((String) this.f6124a.next());
    }
}
