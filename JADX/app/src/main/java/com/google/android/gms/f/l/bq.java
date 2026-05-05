package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public interface bq<K, V> {
    boolean a(@NullableDecl K k, @NullableDecl V v);

    Set<K> e();

    Map<K, Collection<V>> f();
}
