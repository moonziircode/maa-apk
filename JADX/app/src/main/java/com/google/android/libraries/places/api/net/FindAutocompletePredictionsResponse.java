package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.internal.zzgv;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class FindAutocompletePredictionsResponse {
    public abstract List<AutocompletePrediction> getAutocompletePredictions();

    public static FindAutocompletePredictionsResponse newInstance(List<AutocompletePrediction> list) {
        return new zzm(zzgv.zza(list));
    }
}
