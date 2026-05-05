package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class z extends bm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ag f6964a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z(ag agVar, Map map) {
        super(map);
        this.f6964a = agVar;
    }

    @Override // com.google.android.gms.f.l.bm, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        bh.a(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        return this.f6404b.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(@NullableDecl Object obj) {
        return this == obj || this.f6404b.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f6404b.keySet().hashCode();
    }

    @Override // com.google.android.gms.f.l.bm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new y(this, this.f6404b.entrySet().iterator());
    }

    @Override // com.google.android.gms.f.l.bm, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f6404b.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        ag.b(this.f6964a, size);
        return size > 0;
    }
}
