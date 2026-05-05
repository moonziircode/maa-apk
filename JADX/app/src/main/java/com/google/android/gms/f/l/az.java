package com.google.android.gms.f.l;

import java.io.Serializable;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class az<K, V> extends ah<K, V> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    final K f6393a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    final V f6394b;

    az(@NullableDecl K k, @NullableDecl V v) {
        this.f6393a = k;
        this.f6394b = v;
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    @NullableDecl
    public final K getKey() {
        return this.f6393a;
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    @NullableDecl
    public final V getValue() {
        return this.f6394b;
    }

    @Override // com.google.android.gms.f.l.ah, java.util.Map.Entry
    public final V setValue(V v) {
        throw new UnsupportedOperationException();
    }
}
