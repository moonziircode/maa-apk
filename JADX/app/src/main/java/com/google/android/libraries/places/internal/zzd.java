package com.google.android.libraries.places.internal;

import android.os.Build;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class zzd implements zzb {
    private static final boolean zza = zzb();

    private static boolean zzb() {
        try {
            if (Build.VERSION.SDK_INT < 17) {
                return false;
            }
            SystemClock.elapsedRealtimeNanos();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzb
    public final long zza() {
        return SystemClock.elapsedRealtime();
    }
}
