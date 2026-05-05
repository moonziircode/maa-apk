package com.google.android.gms.f.l;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class bo<K, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    private transient Set<Map.Entry<K, V>> f6406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    private transient Set<K> f6407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NullableDecl
    private transient Collection<V> f6408c;

    bo() {
    }

    abstract Set<Map.Entry<K, V>> a();

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.f6406a;
        if (set != null) {
            return set;
        }
        Set<Map.Entry<K, V>> setA = a();
        this.f6406a = setA;
        return setA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        Set<K> set = this.f6407b;
        if (set != null) {
            return set;
        }
        bm bmVar = new bm(this);
        this.f6407b = bmVar;
        return bmVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.f6408c;
        if (collection != null) {
            return collection;
        }
        bn bnVar = new bn(this);
        this.f6408c = bnVar;
        return bnVar;
    }
}
