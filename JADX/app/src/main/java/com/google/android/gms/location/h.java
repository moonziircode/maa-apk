package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator<LocationAvailability> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 0;
        l[] lVarArr = null;
        int iF = com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS;
        int iF2 = 1;
        int iF3 = 1;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                iF3 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 3) {
                jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            } else if (iA2 == 4) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 != 5) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                lVarArr = (l[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, l.CREATOR);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new LocationAvailability(iF, iF2, iF3, jH, lVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationAvailability[] newArray(int i) {
        return new LocationAvailability[i];
    }
}
