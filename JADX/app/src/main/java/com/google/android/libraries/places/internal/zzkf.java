package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzkf implements zzrg {
    INVALID_MOVEMENT(0),
    UNKNOWN_MOVEMENT(1),
    STILL_MOVEMENT(2),
    WALKING_MOVEMENT(3),
    FAST_MOVING_MOVEMENT(4);

    private static final zzrf<zzkf> zzf = new zzrf<zzkf>() { // from class: com.google.android.libraries.places.internal.zzkh
    };
    private final int zzg;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzg;
    }

    public static zzri zzb() {
        return zzkg.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }

    zzkf(int i) {
        this.zzg = i;
    }
}
