package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes.dex */
final class zzbd implements Parcelable.Creator<Place.Type> {
    zzbd() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Type[] newArray(int i) {
        return new Place.Type[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Place.Type createFromParcel(Parcel parcel) {
        return Place.Type.valueOf(parcel.readString());
    }
}
