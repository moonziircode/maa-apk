package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzai implements Parcelable.Creator<zzaf> {
    zzai() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaf[] newArray(int i) {
        return new zzaf[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzaf createFromParcel(Parcel parcel) {
        return new zzaf((ParcelUuid) parcel.readParcelable(ParcelUuid.class.getClassLoader()));
    }
}
