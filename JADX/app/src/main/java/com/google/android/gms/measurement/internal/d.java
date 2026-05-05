package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator<c> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ c createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 0;
        long jH2 = 0;
        long jH3 = 0;
        String strN = null;
        String strN2 = null;
        jz jzVar = null;
        String strN3 = null;
        u uVar = null;
        u uVar2 = null;
        u uVar3 = null;
        boolean zC = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    jzVar = (jz) com.google.android.gms.common.internal.a.b.a(parcel, iA, jz.CREATOR);
                    break;
                case 5:
                    jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 6:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 7:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 8:
                    uVar = (u) com.google.android.gms.common.internal.a.b.a(parcel, iA, u.CREATOR);
                    break;
                case 9:
                    jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 10:
                    uVar2 = (u) com.google.android.gms.common.internal.a.b.a(parcel, iA, u.CREATOR);
                    break;
                case 11:
                    jH3 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 12:
                    uVar3 = (u) com.google.android.gms.common.internal.a.b.a(parcel, iA, u.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new c(strN, strN2, jzVar, jH, zC, strN3, uVar, jH2, uVar2, jH3, uVar3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ c[] newArray(int i) {
        return new c[i];
    }
}
