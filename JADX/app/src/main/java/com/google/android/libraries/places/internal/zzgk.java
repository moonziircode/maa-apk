package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzgk extends zzgj {
    private final /* synthetic */ zzgh zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgk(zzgh zzghVar, zzgi zzgiVar, CharSequence charSequence) {
        super(zzgiVar, charSequence);
        this.zzb = zzghVar;
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    final int zzb(int i) {
        return i + 1;
    }

    @Override // com.google.android.libraries.places.internal.zzgj
    final int zza(int i) {
        return this.zzb.zza.zza(this.zza, i);
    }
}
