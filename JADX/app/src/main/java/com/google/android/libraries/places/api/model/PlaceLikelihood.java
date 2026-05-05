package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzgl;
import com.google.android.libraries.places.internal.zzhb;

/* JADX INFO: loaded from: classes.dex */
public abstract class PlaceLikelihood implements Parcelable {
    public static final double LIKELIHOOD_MAX_VALUE = 1.0d;
    public static final double LIKELIHOOD_MIN_VALUE = 0.0d;

    public abstract double getLikelihood();

    public abstract Place getPlace();

    public static PlaceLikelihood newInstance(Place place, double d2) {
        Double dValueOf = Double.valueOf(0.0d);
        Double dValueOf2 = Double.valueOf(1.0d);
        boolean zZzb = zzhb.zza(dValueOf, dValueOf2).zzb(Double.valueOf(d2));
        Double dValueOf3 = Double.valueOf(d2);
        if (!zZzb) {
            throw new IllegalArgumentException(zzgl.zza("Likelihood must not be out-of-range: %s to %s, but was: %s.", dValueOf, dValueOf2, dValueOf3));
        }
        return new zzar(place, d2);
    }
}
