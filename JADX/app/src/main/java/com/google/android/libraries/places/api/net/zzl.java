package com.google.android.libraries.places.api.net;

import com.google.android.gms.j.a;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzl extends FindCurrentPlaceRequest {
    private final List<Place.Field> zza;
    private final a zzb;

    private zzl(List<Place.Field> list, a aVar) {
        this.zza = list;
        this.zzb = aVar;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest
    public final List<Place.Field> getPlaceFields() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest, com.google.android.libraries.places.internal.zzcq
    public final a getCancellationToken() {
        return this.zzb;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        String strValueOf2 = String.valueOf(this.zzb);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 57 + String.valueOf(strValueOf2).length());
        sb.append("FindCurrentPlaceRequest{placeFields=");
        sb.append(strValueOf);
        sb.append(", cancellationToken=");
        sb.append(strValueOf2);
        sb.append("}");
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        a aVar;
        if (obj == this) {
            return true;
        }
        if (obj instanceof FindCurrentPlaceRequest) {
            FindCurrentPlaceRequest findCurrentPlaceRequest = (FindCurrentPlaceRequest) obj;
            if (this.zza.equals(findCurrentPlaceRequest.getPlaceFields()) && ((aVar = this.zzb) != null ? aVar.equals(findCurrentPlaceRequest.getCancellationToken()) : findCurrentPlaceRequest.getCancellationToken() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.zza.hashCode() ^ 1000003) * 1000003;
        a aVar = this.zzb;
        return iHashCode ^ (aVar == null ? 0 : aVar.hashCode());
    }
}
