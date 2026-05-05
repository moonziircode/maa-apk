package com.google.android.libraries.places.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.libraries.places.internal.zzea;

/* JADX INFO: loaded from: classes.dex */
final class zzee implements Parcelable.Creator<zzea.zza> {
    zzee() {
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzea.zza[] newArray(int i) {
        return new zzea.zza[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzea.zza createFromParcel(Parcel parcel) {
        return zzea.zza.valueOf(parcel.readString());
    }
}
