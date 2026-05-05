package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzhd<E> extends zzgv<E> {
    static final zzgv<Object> zza = new zzhd(new Object[0], 0);
    private final transient Object[] zzb;
    private final transient int zzc;

    zzhd(Object[] objArr, int i) {
        this.zzb = objArr;
        this.zzc = i;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zze() {
        return 0;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final boolean zzg() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final Object[] zzd() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zzf() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzgv, com.google.android.libraries.places.internal.zzgw
    final int zza(Object[] objArr, int i) {
        System.arraycopy(this.zzb, 0, objArr, i, this.zzc);
        return i + this.zzc;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzgg.zza(i, this.zzc);
        return (E) this.zzb[i];
    }
}
