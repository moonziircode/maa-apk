package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.LocalTime;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class zzi extends LocalTime.zza {
    private Integer zza;
    private Integer zzb;

    zzi() {
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime.zza
    final LocalTime.zza zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime.zza
    final LocalTime.zza zzb(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime.zza
    final LocalTime zza() {
        Integer num = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (num == null) {
            strConcat = BuildConfig.FLAVOR.concat(" hours");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" minutes");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzah(this.zza.intValue(), this.zzb.intValue());
    }
}
