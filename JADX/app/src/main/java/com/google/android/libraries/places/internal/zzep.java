package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.TypeFilter;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class zzep {
    zzep() {
    }

    abstract zzep zza(LocationBias locationBias);

    abstract zzep zza(LocationRestriction locationRestriction);

    abstract zzep zza(TypeFilter typeFilter);

    abstract zzep zza(String str);

    abstract zzep zza(List<Place.Field> list);

    abstract zzeq zza();
}
