package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.PlaceLikelihood;
import com.google.android.libraries.places.internal.zzgv;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FindCurrentPlaceResponse {
    public abstract List<PlaceLikelihood> getPlaceLikelihoods();

    public static FindCurrentPlaceResponse newInstance(List<PlaceLikelihood> list) {
        return new zzp(zzgv.zza(list));
    }
}
