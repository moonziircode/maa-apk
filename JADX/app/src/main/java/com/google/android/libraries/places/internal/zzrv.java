package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
abstract class zzrv {
    private static final zzrv zza;
    private static final zzrv zzb;

    private zzrv() {
    }

    abstract void zza(Object obj, long j);

    abstract <L> void zza(Object obj, Object obj2, long j);

    static zzrv zza() {
        return zza;
    }

    static zzrv zzb() {
        return zzb;
    }

    static {
        zzry zzryVar = null;
        zza = new zzrx();
        zzb = new zzsa();
    }
}
