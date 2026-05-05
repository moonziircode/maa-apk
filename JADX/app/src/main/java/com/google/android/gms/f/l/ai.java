package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
abstract class ai<K, V> implements bq<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    private transient Set<K> f6371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    private transient Map<K, Collection<V>> f6372b;

    ai() {
    }

    @Override // com.google.android.gms.f.l.bq
    public boolean a(@NullableDecl K k, @NullableDecl V v) {
        throw null;
    }

    abstract Set<K> c();

    abstract Map<K, Collection<V>> d();

    @Override // com.google.android.gms.f.l.bq
    public final Set<K> e() {
        Set<K> set = this.f6371a;
        if (set != null) {
            return set;
        }
        Set<K> setC = c();
        this.f6371a = setC;
        return setC;
    }

    public final boolean equals(@NullableDecl Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bq) {
            return f().equals(((bq) obj).f());
        }
        return false;
    }

    @Override // com.google.android.gms.f.l.bq
    public final Map<K, Collection<V>> f() {
        Map<K, Collection<V>> map = this.f6372b;
        if (map != null) {
            return map;
        }
        Map<K, Collection<V>> mapD = d();
        this.f6372b = mapD;
        return mapD;
    }

    public final int hashCode() {
        return f().hashCode();
    }

    public final String toString() {
        return ((x) f()).f6959a.toString();
    }
}
