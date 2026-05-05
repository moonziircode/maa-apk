package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
class u<K, V> extends ag<K, V> implements bi<K, V> {
    protected u(Map<K, Collection<V>> map) {
        super(map);
    }

    @Override // com.google.android.gms.f.l.ag
    /* bridge */ /* synthetic */ Collection a() {
        throw null;
    }

    @Override // com.google.android.gms.f.l.ag
    final Collection<V> a(K k, Collection<V> collection) {
        return a(k, (List) collection, null);
    }

    @Override // com.google.android.gms.f.l.bi
    public final List<V> a(@NullableDecl K k) {
        return (List<V>) super.b(k);
    }
}
