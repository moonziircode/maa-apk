package com.google.android.libraries.places.api.model;

import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
final class zzh extends AutocompletePrediction.zza.AbstractC0147zza {
    private Integer zza;
    private Integer zzb;

    zzh() {
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.zza.AbstractC0147zza
    public final AutocompletePrediction.zza.AbstractC0147zza zza(int i) {
        this.zza = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.zza.AbstractC0147zza
    public final AutocompletePrediction.zza.AbstractC0147zza zzb(int i) {
        this.zzb = Integer.valueOf(i);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.zza.AbstractC0147zza
    public final AutocompletePrediction.zza zza() {
        Integer num = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (num == null) {
            strConcat = BuildConfig.FLAVOR.concat(" offset");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" length");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzad(this.zza.intValue(), this.zzb.intValue());
    }
}
