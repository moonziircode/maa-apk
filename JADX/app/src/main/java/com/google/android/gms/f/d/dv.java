package com.google.android.gms.f.d;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class dv<K, V> implements Iterator<Map.Entry<K, V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f5534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator<Map.Entry<K, V>> f5536c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ dn f5537d;

    private dv(dn dnVar) {
        this.f5537d = dnVar;
        this.f5534a = -1;
    }

    /* synthetic */ dv(dn dnVar, Cdo cdo) {
        this(dnVar);
    }

    private final Iterator<Map.Entry<K, V>> a() {
        if (this.f5536c == null) {
            this.f5536c = this.f5537d.f5523c.entrySet().iterator();
        }
        return this.f5536c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f5534a + 1 < this.f5537d.f5522b.size() || (!this.f5537d.f5523c.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Object next() {
        this.f5535b = true;
        int i = this.f5534a + 1;
        this.f5534a = i;
        return i < this.f5537d.f5522b.size() ? (Map.Entry<K, V>) this.f5537d.f5522b.get(this.f5534a) : a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f5535b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f5535b = false;
        this.f5537d.f();
        if (this.f5534a >= this.f5537d.f5522b.size()) {
            a().remove();
            return;
        }
        dn dnVar = this.f5537d;
        int i = this.f5534a;
        this.f5534a = i - 1;
        dnVar.c(i);
    }
}
