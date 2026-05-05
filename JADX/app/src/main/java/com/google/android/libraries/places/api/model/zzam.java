package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzam implements Parcelable.Creator<zzaj> {
    zzam() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaj[] newArray(int i) {
        return new zzaj[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaj createFromParcel(Parcel parcel) {
        return new zzaj(parcel.readArrayList(Period.class.getClassLoader()), parcel.readArrayList(String.class.getClassLoader()));
    }
}
