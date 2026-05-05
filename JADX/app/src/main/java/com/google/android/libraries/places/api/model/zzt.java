package com.google.android.libraries.places.api.model;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
abstract class zzt extends PlaceLikelihood {
    private final Place zza;
    private final double zzb;

    zzt(Place place, double d2) {
        Objects.requireNonNull(place, "Null place");
        this.zza = place;
        this.zzb = d2;
    }

    @Override // com.google.android.libraries.places.api.model.PlaceLikelihood
    public Place getPlace() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.PlaceLikelihood
    public double getLikelihood() {
        return this.zzb;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.zza);
        double d2 = this.zzb;
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 60);
        sb.append("PlaceLikelihood{place=");
        sb.append(strValueOf);
        sb.append(", likelihood=");
        sb.append(d2);
        sb.append("}");
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof PlaceLikelihood) {
            PlaceLikelihood placeLikelihood = (PlaceLikelihood) obj;
            if (this.zza.equals(placeLikelihood.getPlace()) && Double.doubleToLongBits(this.zzb) == Double.doubleToLongBits(placeLikelihood.getLikelihood())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.zza.hashCode() ^ 1000003) * 1000003) ^ ((int) ((Double.doubleToLongBits(this.zzb) >>> 32) ^ Double.doubleToLongBits(this.zzb)));
    }
}
