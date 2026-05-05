package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.model.RectangularBounds;
import com.karumi.dexter.BuildConfig;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzx extends RectangularBounds.zza {
    private LatLng zza;
    private LatLng zzb;

    zzx() {
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds.zza
    final RectangularBounds.zza zza(LatLng latLng) {
        Objects.requireNonNull(latLng, "Null southwest");
        this.zza = latLng;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds.zza
    final RectangularBounds.zza zzb(LatLng latLng) {
        Objects.requireNonNull(latLng, "Null northeast");
        this.zzb = latLng;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds.zza
    final RectangularBounds zza() {
        LatLng latLng = this.zza;
        String strConcat = BuildConfig.FLAVOR;
        if (latLng == null) {
            strConcat = BuildConfig.FLAVOR.concat(" southwest");
        }
        if (this.zzb == null) {
            strConcat = String.valueOf(strConcat).concat(" northeast");
        }
        if (!strConcat.isEmpty()) {
            String strValueOf = String.valueOf(strConcat);
            throw new IllegalStateException(strValueOf.length() != 0 ? "Missing required properties:".concat(strValueOf) : new String("Missing required properties:"));
        }
        return new zzav(this.zza, this.zzb);
    }
}
