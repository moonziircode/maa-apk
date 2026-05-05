package com.google.android.libraries.places.api.net;

import com.google.android.gms.j.a;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzcq;
import com.google.android.libraries.places.internal.zzgv;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FindCurrentPlaceRequest implements zzcq {

    public static abstract class Builder {
        public abstract Builder setCancellationToken(a aVar);

        abstract Builder zza(List<Place.Field> list);

        abstract FindCurrentPlaceRequest zza();

        public FindCurrentPlaceRequest build() {
            zza(zzgv.zza(zza().getPlaceFields()));
            return zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcq
    public abstract a getCancellationToken();

    public abstract List<Place.Field> getPlaceFields();

    public static FindCurrentPlaceRequest newInstance(List<Place.Field> list) {
        return builder(list).build();
    }

    public static Builder builder(List<Place.Field> list) {
        return new zzn().zza(list);
    }
}
