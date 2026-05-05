package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lz implements Parcelable.Creator<lj> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lj createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 3) {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 4) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lj(iF, strN, strN2, strN3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lj[] newArray(int i) {
        return new lj[i];
    }
}
