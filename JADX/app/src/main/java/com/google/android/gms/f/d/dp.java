package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class dp<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Iterator<Map.Entry<K, V>> f5526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ dn f5527c;

    private dp(dn dnVar) {
        this.f5527c = dnVar;
        this.f5525a = dnVar.f5522b.size();
    }

    /* synthetic */ dp(dn dnVar, Cdo cdo) {
        this(dnVar);
    }

    private final Iterator<Map.Entry<K, V>> a() {
        if (this.f5526b == null) {
            this.f5526b = this.f5527c.f.entrySet().iterator();
        }
        return this.f5526b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f5525a;
        return (i > 0 && i <= this.f5527c.f5522b.size()) || a().hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        Map.Entry<K, V> next;
        if (a().hasNext()) {
            next = a().next();
        } else {
            List list = this.f5527c.f5522b;
            int i = this.f5525a - 1;
            this.f5525a = i;
            next = (Map.Entry<K, V>) list.get(i);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
