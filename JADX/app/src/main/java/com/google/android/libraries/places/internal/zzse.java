package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzse implements zzsj {
    private zzsj[] zza;

    zzse(zzsj... zzsjVarArr) {
        this.zza = zzsjVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final boolean zza(Class<?> cls) {
        for (zzsj zzsjVar : this.zza) {
            if (zzsjVar.zza(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzsj
    public final zzsk zzb(Class<?> cls) {
        for (zzsj zzsjVar : this.zza) {
            if (zzsjVar.zza(cls)) {
                return zzsjVar.zzb(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
