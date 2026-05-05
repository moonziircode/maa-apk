package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public enum zzkd implements zzrg {
    INVALID_STATE(0),
    NOT_INITIALIZED(1),
    NO_GEOFENCE(2),
    DISABLED(3),
    HAS_GEOFENCE(4),
    UNAVAILABLE_ACTIVITY(5),
    UNKNOWN_ACTIVITY(6),
    STILL_ACTIVITY(7),
    WALKING_ACTIVITY(8),
    FAST_MOVING_ACTIVITY(9),
    BACKGROUND_USER(10),
    CHRE_GEOFENCING(11);

    private static final zzrf<zzkd> zzm = new zzrf<zzkd>() { // from class: com.google.android.libraries.places.internal.zzkc
    };
    private final int zzn;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzn;
    }

    public static zzri zzb() {
        return zzke.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzn + " name=" + name() + '>';
    }

    zzkd(int i) {
        this.zzn = i;
    }
}
