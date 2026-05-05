package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzqt {
    private static final zzqr<?> zza = new zzqu();
    private static final zzqr<?> zzb = zzc();

    private static zzqr<?> zzc() {
        try {
            return (zzqr) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    static zzqr<?> zza() {
        return zza;
    }

    static zzqr<?> zzb() {
        zzqr<?> zzqrVar = zzb;
        if (zzqrVar != null) {
            return zzqrVar;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
