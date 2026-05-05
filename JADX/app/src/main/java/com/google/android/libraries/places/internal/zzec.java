package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzea;

/* JADX INFO: loaded from: classes.dex */
final class zzec implements Parcelable.Creator<zzea> {
    zzec() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzea[] newArray(int i) {
        return new zzea[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzea createFromParcel(Parcel parcel) {
        return new zzea((zzea.zza) parcel.readParcelable(zzea.zza.class.getClassLoader()), parcel.readString(), parcel.readString(), parcel.readInt() != 0);
    }
}
