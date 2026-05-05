package com.google.android.libraries.places.internal;

import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: Add missing generic type declarations: [V, K] */
/* JADX INFO: loaded from: classes.dex */
final class zzhi<K, V> extends zzgv<Map.Entry<K, V>> {
    private final /* synthetic */ zzhf zza;

    zzhi(zzhf zzhfVar) {
        this.zza = zzhfVar;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    public final boolean zzg() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.zzd;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        zzgg.zza(i, this.zza.zzd);
        int i2 = i * 2;
        return new AbstractMap.SimpleImmutableEntry(this.zza.zzb[i2], this.zza.zzb[i2 + 1]);
    }
}
