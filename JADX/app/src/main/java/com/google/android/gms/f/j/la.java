package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class la implements Iterator<Map.Entry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ le f6125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6126b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f6127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Iterator<Map.Entry> f6128d;

    /* synthetic */ la(le leVar, ky kyVar) {
        this.f6125a = leVar;
    }

    private final Iterator<Map.Entry> a() {
        if (this.f6128d == null) {
            this.f6128d = this.f6125a.f6132c.entrySet().iterator();
        }
        return this.f6128d;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f6126b + 1 >= this.f6125a.f6131b.size()) {
            return !this.f6125a.f6132c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry next() {
        this.f6127c = true;
        int i = this.f6126b + 1;
        this.f6126b = i;
        return i < this.f6125a.f6131b.size() ? (Map.Entry) this.f6125a.f6131b.get(this.f6126b) : a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f6127c) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f6127c = false;
        this.f6125a.f();
        if (this.f6126b >= this.f6125a.f6131b.size()) {
            a().remove();
            return;
        }
        le leVar = this.f6125a;
        int i = this.f6126b;
        this.f6126b = i - 1;
        leVar.b(i);
    }
}
