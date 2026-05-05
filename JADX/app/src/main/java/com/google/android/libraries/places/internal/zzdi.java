package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;

/* JADX INFO: loaded from: classes.dex */
final class zzdi extends zzeq {
    private final zzgv<Place.Field> zza;
    private final LocationBias zzb;
    private final LocationRestriction zzc;
    private final String zzd;
    private final TypeFilter zze;

    private zzdi(zzgv<Place.Field> zzgvVar, LocationBias locationBias, LocationRestriction locationRestriction, String str, TypeFilter typeFilter) {
        this.zza = zzgvVar;
        this.zzb = locationBias;
        this.zzc = locationRestriction;
        this.zzd = str;
        this.zze = typeFilter;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final zzgv<Place.Field> zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final LocationBias zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final LocationRestriction zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final String zzd() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzeq
    public final TypeFilter zze() {
        return this.zze;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        String strValueOf3 = String.valueOf(this.zzc);
        String str = this.zzd;
        String strValueOf4 = String.valueOf(this.zze);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 93 + String.valueOf(strValueOf2).length() + String.valueOf(strValueOf3).length() + String.valueOf(str).length() + String.valueOf(strValueOf4).length());
        sb.append("AutocompleteOptions{placeFields=");
        sb.append(strValueOf);
        sb.append(", locationBias=");
        sb.append(strValueOf2);
        sb.append(", locationRestriction=");
        sb.append(strValueOf3);
        sb.append(", country=");
        sb.append(str);
        sb.append(", typeFilter=");
        sb.append(strValueOf4);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        LocationBias locationBias;
        LocationRestriction locationRestriction;
        String str;
        TypeFilter typeFilter;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzeq) {
            zzeq zzeqVar = (zzeq) obj;
            if (this.zza.equals(zzeqVar.zza()) && ((locationBias = this.zzb) != null ? locationBias.equals(zzeqVar.zzb()) : zzeqVar.zzb() == null) && ((locationRestriction = this.zzc) != null ? locationRestriction.equals(zzeqVar.zzc()) : zzeqVar.zzc() == null) && ((str = this.zzd) != null ? str.equals(zzeqVar.zzd()) : zzeqVar.zzd() == null) && ((typeFilter = this.zze) != null ? typeFilter.equals(zzeqVar.zze()) : zzeqVar.zze() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        LocationBias locationBias = this.zzb;
        int iHashCode2 = (iHashCode ^ (locationBias == null ? 0 : locationBias.hashCode())) * 1000003;
        LocationRestriction locationRestriction = this.zzc;
        int iHashCode3 = (iHashCode2 ^ (locationRestriction == null ? 0 : locationRestriction.hashCode())) * 1000003;
        String str = this.zzd;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        TypeFilter typeFilter = this.zze;
        return iHashCode4 ^ (typeFilter != null ? typeFilter.hashCode() : 0);
    }
}
