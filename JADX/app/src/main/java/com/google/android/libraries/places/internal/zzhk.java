package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzhk extends zzgv<Object> {
    private final transient Object[] zza;
    private final transient int zzb;
    private final transient int zzc;

    zzhk(Object[] objArr, int i, int i2) {
        this.zza = objArr;
        this.zzb = i;
        this.zzc = i2;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final boolean zzg() {
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzgg.zza(i, this.zzc);
        return this.zza[(i * 2) + this.zzb];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }
}
