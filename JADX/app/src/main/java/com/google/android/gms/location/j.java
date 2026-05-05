package com.google.android.gms.location;

import android.location.Location;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j implements Parcelable.Creator<LocationResult> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationResult createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        List<Location> listC = LocationResult.f7484a;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            if (com.google.android.gms.common.internal.a.b.a(iA) != 1) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                listC = com.google.android.gms.common.internal.a.b.c(parcel, iA, Location.CREATOR);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new LocationResult(listC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationResult[] newArray(int i) {
        return new LocationResult[i];
    }
}
