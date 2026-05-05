package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
final class zzeo implements Parcelable.Creator<zzel> {
    zzeo() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzel[] newArray(int i) {
        return new zzel[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzel createFromParcel(Parcel parcel) {
        return zzel.zza(parcel);
    }
}
