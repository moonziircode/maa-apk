package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mx implements Parcelable.Creator<ij> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ij createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 3) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 4) {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 5) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ij(iF, strN, strN2, strN3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ij[] newArray(int i) {
        return new ij[i];
    }
}
