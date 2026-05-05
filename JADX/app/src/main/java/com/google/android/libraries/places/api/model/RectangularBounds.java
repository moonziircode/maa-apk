package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public abstract class RectangularBounds implements LocationBias, LocationRestriction {

    static abstract class zza {
        zza() {
        }

        abstract zza zza(LatLng latLng);

        abstract RectangularBounds zza();

        abstract zza zzb(LatLng latLng);
    }

    public abstract LatLng getNortheast();

    public abstract LatLng getSouthwest();

    public static RectangularBounds newInstance(LatLngBounds latLngBounds) {
        return new zzx().zza(latLngBounds.f7551a).zzb(latLngBounds.f7552b).zza();
    }

    public static RectangularBounds newInstance(LatLng latLng, LatLng latLng2) {
        return newInstance(new LatLngBounds(latLng, latLng2));
    }
}
