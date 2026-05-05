package com.google.android.gms.g;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator<a> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        byte[] bArrQ = null;
        byte[][] bArrR = null;
        byte[][] bArrR2 = null;
        byte[][] bArrR3 = null;
        byte[][] bArrR4 = null;
        int[] iArrS = null;
        byte[][] bArrR5 = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    bArrQ = com.google.android.gms.common.internal.a.b.q(parcel, iA);
                    break;
                case 4:
                    bArrR = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                case 5:
                    bArrR2 = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                case 6:
                    bArrR3 = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                case 7:
                    bArrR4 = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                case 8:
                    iArrS = com.google.android.gms.common.internal.a.b.s(parcel, iA);
                    break;
                case 9:
                    bArrR5 = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new a(strN, bArrQ, bArrR, bArrR2, bArrR3, bArrR4, iArrS, bArrR5);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ a[] newArray(int i) {
        return new a[i];
    }
}
