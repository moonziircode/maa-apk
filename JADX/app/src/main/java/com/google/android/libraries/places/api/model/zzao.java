package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzao implements Parcelable.Creator<zzal> {
    zzao() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzal[] newArray(int i) {
        return new zzal[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzal createFromParcel(Parcel parcel) {
        return new zzal((TimeOfWeek) parcel.readParcelable(TimeOfWeek.class.getClassLoader()), (TimeOfWeek) parcel.readParcelable(TimeOfWeek.class.getClassLoader()));
    }
}
