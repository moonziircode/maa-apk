package com.google.android.libraries.places.internal;

import com.a.a.a.k;

/* JADX INFO: loaded from: classes.dex */
public enum zzmv implements zzrg {
    SUCCESS(0),
    GEOFENCE_NOT_AVAILABLE(k.DEFAULT_IMAGE_TIMEOUT_MS),
    GEOFENCE_TOO_MANY_GEOFENCES(1001),
    GEOFENCE_TOO_MANY_PENDING_INTENTS(1002),
    GEOFENCE_CURRENT_LOCATION_UNKNOWN(1003);

    private static final zzrf<zzmv> zzf = new zzrf<zzmv>() { // from class: com.google.android.libraries.places.internal.zzmx
    };
    private final int zzg;

    @Override // com.google.android.libraries.places.internal.zzrg
    public final int zza() {
        return this.zzg;
    }

    public static zzri zzb() {
        return zzmw.zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "<" + getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzg + " name=" + name() + '>';
    }

    zzmv(int i) {
        this.zzg = i;
    }
}
