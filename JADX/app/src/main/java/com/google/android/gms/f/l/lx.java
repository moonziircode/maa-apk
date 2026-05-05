package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lx implements Parcelable.Creator<lh> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lh createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        lm lmVar = null;
        String strN = null;
        String strN2 = null;
        ln[] lnVarArr = null;
        lj[] ljVarArr = null;
        String[] strArrT = null;
        le[] leVarArr = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    lmVar = (lm) com.google.android.gms.common.internal.a.b.a(parcel, iA, lm.CREATOR);
                    break;
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    lnVarArr = (ln[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, ln.CREATOR);
                    break;
                case 5:
                    ljVarArr = (lj[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, lj.CREATOR);
                    break;
                case 6:
                    strArrT = com.google.android.gms.common.internal.a.b.t(parcel, iA);
                    break;
                case 7:
                    leVarArr = (le[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, le.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lh(lmVar, strN, strN2, lnVarArr, ljVarArr, strArrT, leVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lh[] newArray(int i) {
        return new lh[i];
    }
}
