package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ka implements Parcelable.Creator<jz> {
    static void a(jz jzVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 1, jzVar.f8112a);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, jzVar.f8113b, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, jzVar.f8114c);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, jzVar.f8115d, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, (Float) null, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 6, jzVar.e, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 7, jzVar.f, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 8, jzVar.g, false);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ jz createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        Long lI = null;
        Float fK = null;
        String strN2 = null;
        String strN3 = null;
        Double dM = null;
        long jH = 0;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 4:
                    lI = com.google.android.gms.common.internal.a.b.i(parcel, iA);
                    break;
                case 5:
                    fK = com.google.android.gms.common.internal.a.b.k(parcel, iA);
                    break;
                case 6:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 7:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 8:
                    dM = com.google.android.gms.common.internal.a.b.m(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new jz(iF, strN, jH, lI, fK, strN2, strN3, dM);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ jz[] newArray(int i) {
        return new jz[i];
    }
}
