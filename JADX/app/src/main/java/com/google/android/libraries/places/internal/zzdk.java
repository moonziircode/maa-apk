package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import com.karumi.dexter.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzdk extends zzep {
    private zzgv<Place.Field> zza;
    private LocationBias zzb;
    private LocationRestriction zzc;
    private String zzd;
    private TypeFilter zze;

    zzdk() {
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzep zza(List<Place.Field> list) {
        this.zza = zzgv.zza(list);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzep zza(LocationBias locationBias) {
        this.zzb = locationBias;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzep zza(LocationRestriction locationRestriction) {
        this.zzc = locationRestriction;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzep zza(String str) {
        this.zzd = str;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzep zza(TypeFilter typeFilter) {
        this.zze = typeFilter;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzep
    final zzeq zza() {
        zzgv<Place.Field> zzgvVar = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (zzgvVar == null) {
            strConcat = BuildConfig.FLAVOR.concat(" placeFields");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzdi(this.zza, this.zzb, this.zzc, this.zzd, this.zze);
    }
}
