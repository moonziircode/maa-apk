package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class bp implements Parcelable.Creator<bo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ bo createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 0;
        long jH2 = 0;
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        Bundle bundleP = null;
        String strN4 = null;
        boolean zC = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 2:
                    jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 3:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 4:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 6:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 7:
                    bundleP = com.google.android.gms.common.internal.a.b.p(parcel, iA);
                    break;
                case 8:
                    strN4 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new bo(jH, jH2, zC, strN, strN2, strN3, bundleP, strN4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ bo[] newArray(int i) {
        return new bo[i];
    }
}
