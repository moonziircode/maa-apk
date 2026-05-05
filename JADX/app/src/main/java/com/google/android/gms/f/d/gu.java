package com.google.android.gms.f.d;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class gu implements Parcelable.Creator<gt> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ gt createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        int iF = 0;
        int iF2 = 0;
        boolean zC = true;
        boolean zC2 = false;
        int iF3 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 4:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 5:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 6:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 7:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 8:
                    strN4 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 9:
                    zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 10:
                    iF3 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new gt(strN, iF, iF2, strN2, strN3, zC, strN4, zC2, iF3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ gt[] newArray(int i) {
        return new gt[i];
    }
}
