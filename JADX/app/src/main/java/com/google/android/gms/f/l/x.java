package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class x extends bo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient Map f6959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ag f6960b;

    x(ag agVar, Map map) {
        this.f6960b = agVar;
        this.f6959a = map;
    }

    @Override // com.google.android.gms.f.l.bo
    protected final Set<Map.Entry> a() {
        return new v(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (this.f6959a == this.f6960b.f6369a) {
            this.f6960b.b();
        } else {
            bh.a(new w(this));
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return bp.b(this.f6959a, obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(@NullableDecl Object obj) {
        return this == obj || this.f6959a.equals(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        Collection collection = (Collection) bp.a(this.f6959a, obj);
        if (collection == null) {
            return null;
        }
        return this.f6960b.a(obj, collection);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.f6959a.hashCode();
    }

    @Override // com.google.android.gms.f.l.bo, java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return this.f6960b.e();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* synthetic */ Object remove(Object obj) {
        Collection collection = (Collection) this.f6959a.remove(obj);
        if (collection == null) {
            return null;
        }
        Collection collectionA = this.f6960b.a();
        collectionA.addAll(collection);
        ag.b(this.f6960b, collection.size());
        collection.clear();
        return collectionA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6959a.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.f6959a.toString();
    }
}
