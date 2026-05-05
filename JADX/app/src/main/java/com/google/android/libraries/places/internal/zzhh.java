package com.google.android.libraries.places.internal;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class zzhh<K> extends zzhc<K> {
    private final transient zzha<K, ?> zza;
    private final transient zzgv<K> zzb;

    zzhh(zzha<K, ?> zzhaVar, zzgv<K> zzgvVar) {
        this.zza = zzhaVar;
        this.zzb = zzgvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final boolean zzg() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    /* JADX INFO: renamed from: zzb */
    public final zzhm<K> iterator() {
        return (zzhm) zzc().iterator();
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zza(Object[] objArr, int i) {
        return zzc().zza(objArr, i);
    }

    @Override // com.google.android.libraries.places.internal.zzhc, com.google.android.libraries.places.internal.zzgw
    public final zzgv<K> zzc() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzgw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@NullableDecl Object obj) {
        return this.zza.get(obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.android.libraries.places.internal.zzhc, com.google.android.libraries.places.internal.zzgw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
