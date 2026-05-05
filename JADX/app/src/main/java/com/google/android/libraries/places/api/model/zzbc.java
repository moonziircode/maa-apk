package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes.dex */
final class zzbc implements Parcelable.Creator<Place.Field> {
    zzbc() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Field[] newArray(int i) {
        return new Place.Field[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Field createFromParcel(Parcel parcel) {
        return Place.Field.valueOf(parcel.readString());
    }
}
