package com.google.android.gms.f.h;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ae implements Parcelable.Creator<ad> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ad createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        com.google.android.gms.location.n nVar = ad.f5779b;
        List<com.google.android.gms.common.internal.d> listC = ad.f5778a;
        String strN = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                nVar = (com.google.android.gms.location.n) com.google.android.gms.common.internal.a.b.a(parcel, iA, com.google.android.gms.location.n.CREATOR);
            } else if (iA2 == 2) {
                listC = com.google.android.gms.common.internal.a.b.c(parcel, iA, com.google.android.gms.common.internal.d.CREATOR);
            } else if (iA2 != 3) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ad(nVar, listC, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ad[] newArray(int i) {
        return new ad[i];
    }
}
