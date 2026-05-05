package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class bx<K> implements Iterator<Map.Entry<K, Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator<Map.Entry<K, Object>> f5462a;

    public bx(Iterator<Map.Entry<K, Object>> it) {
        this.f5462a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5462a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, Object> next = this.f5462a.next();
        return next.getValue() instanceof bu ? new bw(next) : next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f5462a.remove();
    }
}
