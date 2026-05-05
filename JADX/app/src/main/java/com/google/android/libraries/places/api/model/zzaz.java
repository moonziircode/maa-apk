package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzaz implements Parcelable.Creator<zzax> {
    zzaz() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzax[] newArray(int i) {
        return new zzax[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzax createFromParcel(Parcel parcel) {
        return new zzax((DayOfWeek) parcel.readParcelable(DayOfWeek.class.getClassLoader()), (LocalTime) parcel.readParcelable(LocalTime.class.getClassLoader()));
    }
}
