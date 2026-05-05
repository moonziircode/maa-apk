package com.google.android.libraries.places.api.net;

import com.google.android.gms.j.a;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzcq;
import com.google.android.libraries.places.internal.zzgv;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FetchPlaceRequest implements zzcq {

    public static abstract class Builder {
        public abstract Builder setCancellationToken(a aVar);

        public abstract Builder setSessionToken(AutocompleteSessionToken autocompleteSessionToken);

        abstract Builder zza(String str);

        abstract Builder zza(List<Place.Field> list);

        abstract FetchPlaceRequest zza();

        public FetchPlaceRequest build() {
            zza(zzgv.zza(zza().getPlaceFields()));
            return zza();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzcq
    public abstract a getCancellationToken();

    public abstract List<Place.Field> getPlaceFields();

    public abstract String getPlaceId();

    public abstract AutocompleteSessionToken getSessionToken();

    public static FetchPlaceRequest newInstance(String str, List<Place.Field> list) {
        return builder(str, list).build();
    }

    public static Builder builder(String str, List<Place.Field> list) {
        return new zzf().zza(str).zza(list);
    }
}
