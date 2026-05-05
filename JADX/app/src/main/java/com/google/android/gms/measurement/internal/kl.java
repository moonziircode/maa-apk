package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class kl implements Parcelable.Creator<kk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ kk createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 0;
        long jH2 = 0;
        long jH3 = 0;
        long jH4 = 0;
        long jH5 = 0;
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        String strN5 = null;
        String strN6 = null;
        String strN7 = null;
        Boolean boolD = null;
        ArrayList<String> arrayListU = null;
        String strN8 = null;
        String strN9 = BuildConfig.FLAVOR;
        long jH6 = -2147483648L;
        boolean zC = true;
        boolean zC2 = false;
        int iF = 0;
        boolean zC3 = true;
        boolean zC4 = false;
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
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    strN4 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 6:
                    jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 7:
                    jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 8:
                    strN5 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 9:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 10:
                    zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 11:
                    jH6 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 12:
                    strN6 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 13:
                    jH3 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 14:
                    jH4 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 15:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 16:
                    zC3 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 17:
                case 20:
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
                case 18:
                    zC4 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 19:
                    strN7 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 21:
                    boolD = com.google.android.gms.common.internal.a.b.d(parcel, iA);
                    break;
                case 22:
                    jH5 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 23:
                    arrayListU = com.google.android.gms.common.internal.a.b.u(parcel, iA);
                    break;
                case 24:
                    strN8 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 25:
                    strN9 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new kk(strN, strN2, strN3, strN4, jH, jH2, strN5, zC, zC2, jH6, strN6, jH3, jH4, iF, zC3, zC4, strN7, boolD, jH5, arrayListU, strN8, strN9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ kk[] newArray(int i) {
        return new kk[i];
    }
}
