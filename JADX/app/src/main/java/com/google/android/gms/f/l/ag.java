package com.google.android.gms.f.l;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.RandomAccess;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class ag<K, V> extends ai<K, V> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Map<K, Collection<V>> f6369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f6370b;

    protected ag(Map<K, Collection<V>> map) {
        if (!map.isEmpty()) {
            throw new IllegalArgumentException();
        }
        this.f6369a = map;
    }

    static /* synthetic */ int a(ag agVar, int i) {
        int i2 = agVar.f6370b + i;
        agVar.f6370b = i2;
        return i2;
    }

    static /* synthetic */ void a(ag agVar, Object obj) {
        Collection<V> collectionRemove;
        Map<K, Collection<V>> map = agVar.f6369a;
        Objects.requireNonNull(map);
        try {
            collectionRemove = map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            collectionRemove = null;
        }
        Collection<V> collection = collectionRemove;
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            agVar.f6370b -= size;
        }
    }

    static /* synthetic */ int b(ag agVar) {
        int i = agVar.f6370b;
        agVar.f6370b = i - 1;
        return i;
    }

    static /* synthetic */ int b(ag agVar, int i) {
        int i2 = agVar.f6370b - i;
        agVar.f6370b = i2;
        return i2;
    }

    static /* synthetic */ int c(ag agVar) {
        int i = agVar.f6370b;
        agVar.f6370b = i + 1;
        return i;
    }

    abstract Collection<V> a();

    Collection<V> a(@NullableDecl K k, Collection<V> collection) {
        throw null;
    }

    final List<V> a(@NullableDecl K k, List<V> list, @NullableDecl ad adVar) {
        return list instanceof RandomAccess ? new aa(this, k, list, adVar) : new af(this, k, list, adVar);
    }

    @Override // com.google.android.gms.f.l.ai, com.google.android.gms.f.l.bq
    public final boolean a(@NullableDecl K k, @NullableDecl V v) {
        Collection<V> collection = this.f6369a.get(k);
        if (collection != null) {
            if (!collection.add(v)) {
                return false;
            }
            this.f6370b++;
            return true;
        }
        Collection<V> collectionA = a();
        if (!collectionA.add(v)) {
            throw new AssertionError("New Collection violated the Collection spec");
        }
        this.f6370b++;
        this.f6369a.put(k, collectionA);
        return true;
    }

    public final Collection<V> b(@NullableDecl K k) {
        Collection<V> collectionA = this.f6369a.get(k);
        if (collectionA == null) {
            collectionA = a();
        }
        return a((Object) k, (Collection) collectionA);
    }

    public final void b() {
        Iterator<Collection<V>> it = this.f6369a.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.f6369a.clear();
        this.f6370b = 0;
    }

    @Override // com.google.android.gms.f.l.ai
    final Set<K> c() {
        return new z(this, this.f6369a);
    }

    @Override // com.google.android.gms.f.l.ai
    final Map<K, Collection<V>> d() {
        return new x(this, this.f6369a);
    }
}
