package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ah implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        r rVar = null;
        int[] iArrS = null;
        boolean zC = false;
        boolean zC2 = false;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                rVar = (r) com.google.android.gms.common.internal.a.b.a(parcel, iA, r.CREATOR);
            } else if (iA2 == 2) {
                zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else if (iA2 == 3) {
                zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else if (iA2 == 4) {
                iArrS = com.google.android.gms.common.internal.a.b.s(parcel, iA);
            } else if (iA2 == 5) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new f(rVar, zC, zC2, iArrS, iF);
    }
}
