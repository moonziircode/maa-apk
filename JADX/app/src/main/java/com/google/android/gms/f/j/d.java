package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
final class d implements Iterator<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f5928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f5929b;

    d(f fVar, Iterator it, Iterator it2) {
        this.f5928a = it;
        this.f5929b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f5928a.hasNext()) {
            return true;
        }
        return this.f5929b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ q next() {
        if (this.f5928a.hasNext()) {
            return new u(((Integer) this.f5928a.next()).toString());
        }
        if (this.f5929b.hasNext()) {
            return new u((String) this.f5929b.next());
        }
        throw new NoSuchElementException();
    }
}
