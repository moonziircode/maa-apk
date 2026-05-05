package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzrb;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzqu extends zzqr<Object> {
    zzqu() {
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final boolean zza(zzsm zzsmVar) {
        return zzsmVar instanceof zzrb.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final zzqw<Object> zza(Object obj) {
        return ((zzrb.zzd) obj).zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final zzqw<Object> zzb(Object obj) {
        zzrb.zzd zzdVar = (zzrb.zzd) obj;
        if (zzdVar.zzc.zzc()) {
            zzdVar.zzc = (zzqw) zzdVar.zzc.clone();
        }
        return zzdVar.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final void zzc(Object obj) {
        zza(obj).zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final int zza(Map.Entry<?, ?> entry) {
        entry.getKey();
        throw new NoSuchMethodError();
    }

    @Override // com.google.android.libraries.places.internal.zzqr
    final void zza(zzul zzulVar, Map.Entry<?, ?> entry) throws IOException {
        entry.getKey();
        throw new NoSuchMethodError();
    }
}
