package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: loaded from: classes.dex */
final class zzgx<E> extends zzgv<E> {
    private final transient int zza;
    private final transient int zzb;
    private final /* synthetic */ zzgv zzc;

    zzgx(zzgv zzgvVar, int i, int i2) {
        this.zzc = zzgvVar;
        this.zza = i;
        this.zzb = i2;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final boolean zzg() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final Object[] zzd() {
        return this.zzc.zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zze() {
        return this.zzc.zze() + this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzgw
    final int zzf() {
        return this.zzc.zze() + this.zza + this.zzb;
    }

    @Override // java.util.List
    public final E get(int i) {
        zzgg.zza(i, this.zzb);
        return this.zzc.get(i + this.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzgv
    /* JADX INFO: renamed from: zza */
    public final zzgv<E> subList(int i, int i2) {
        zzgg.zza(i, i2, this.zzb);
        zzgv zzgvVar = this.zzc;
        int i3 = this.zza;
        return (zzgv) zzgvVar.subList(i + i3, i2 + i3);
    }

    @Override // com.google.android.libraries.places.internal.zzgv, java.util.List
    public final /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}
