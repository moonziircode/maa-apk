package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class zzu extends RectangularBounds {
    private final LatLng zza;
    private final LatLng zzb;

    zzu(LatLng latLng, LatLng latLng2) {
        Objects.requireNonNull(latLng, "Null southwest");
        this.zza = latLng;
        Objects.requireNonNull(latLng2, "Null northeast");
        this.zzb = latLng2;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public LatLng getSouthwest() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public LatLng getNortheast() {
        return this.zzb;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 41 + String.valueOf(strValueOf2).length());
        sb.append("RectangularBounds{southwest=");
        sb.append(strValueOf);
        sb.append(", northeast=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof RectangularBounds) {
            RectangularBounds rectangularBounds = (RectangularBounds) obj;
            if (this.zza.equals(rectangularBounds.getSouthwest()) && this.zzb.equals(rectangularBounds.getNortheast())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
    }
}
