package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.AutocompletePrediction;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes.dex */
final class zzae implements Parcelable.Creator<zzab> {
    zzae() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzab[] newArray(int i) {
        return new zzab[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzab createFromParcel(Parcel parcel) {
        return new zzab(parcel.readString(), parcel.readArrayList(Place.Type.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readArrayList(AutocompletePrediction.zza.class.getClassLoader()), parcel.readArrayList(AutocompletePrediction.zza.class.getClassLoader()), parcel.readArrayList(AutocompletePrediction.zza.class.getClassLoader()));
    }
}
