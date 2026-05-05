package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzgy<E> extends zzgo<E> {
    private final zzgv<E> zza;

    zzgy(zzgv<E> zzgvVar, int i) {
        super(zzgvVar.size(), i);
        this.zza = zzgvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzgo
    protected final E zza(int i) {
        return this.zza.get(i);
    }
}
