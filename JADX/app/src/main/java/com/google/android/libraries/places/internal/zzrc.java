package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;

/* JADX INFO: loaded from: classes.dex */
final class zzrc implements zzsj {
    private static final zzrc zza = new zzrc();

    private zzrc() {
    }

    public static zzrc zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final boolean zza(Class<?> cls) {
        return zzrb.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final zzsk zzb(Class<?> cls) {
        if (!zzrb.class.isAssignableFrom(cls)) {
            String strValueOf = String.valueOf(cls.getName());
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "Unsupported message type: ".concat(strValueOf) : new String("Unsupported message type: "));
        }
        try {
            return (zzsk) zzrb.zza(cls.asSubclass(zzrb.class)).zza(zzrb.zzc.zzc, (Object) null, (Object) null);
        } catch (Exception e) {
            String strValueOf2 = String.valueOf(cls.getName());
            throw new RuntimeException(strValueOf2.length() != 0 ? "Unable to get message info for ".concat(strValueOf2) : new String("Unable to get message info for "), e);
        }
    }
}
