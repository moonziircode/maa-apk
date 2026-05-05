package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class w implements Iterator<Map.Entry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator<Map.Entry> f6956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    Collection f6957b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ x f6958c;

    w(x xVar) {
        this.f6958c = xVar;
        this.f6956a = xVar.f6959a.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6956a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* synthetic */ Map.Entry next() {
        Map.Entry next = this.f6956a.next();
        this.f6957b = (Collection) next.getValue();
        x xVar = this.f6958c;
        Object key = next.getKey();
        return new az(key, xVar.f6960b.a(key, (Collection) next.getValue()));
    }

    @Override // java.util.Iterator
    public final void remove() {
        r.a(this.f6957b != null, "no calls to next() since the last call to remove()");
        this.f6956a.remove();
        ag.b(this.f6958c.f6960b, this.f6957b.size());
        this.f6957b.clear();
        this.f6957b = null;
    }
}
