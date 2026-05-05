package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzhf<K, V> extends zzhc<Map.Entry<K, V>> {
    private final transient zzha<K, V> zza;
    private final transient Object[] zzb;
    private final transient int zzc = 0;
    private final transient int zzd;

    zzhf(zzha<K, V> zzhaVar, Object[] objArr, int i, int i2) {
        this.zza = zzhaVar;
        this.zzb = objArr;
        this.zzd = i2;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final boolean zzg() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    /* JADX INFO: renamed from: zzb */
    public final zzhm<Map.Entry<K, V>> iterator() {
        return (zzhm) zzc().iterator();
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zza(Object[] objArr, int i) {
        return zzc().zza(objArr, i);
    }

    @Override // com.google.android.libraries.places.internal.zzhc
    final zzgv<Map.Entry<K, V>> zza() {
        return new zzhi(this);
    }

    @Override // com.google.android.libraries.places.internal.zzgw, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && value.equals(this.zza.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzhc, com.google.android.libraries.places.internal.zzgw, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final /* synthetic */ Iterator iterator() {
        return iterator();
    }
}
