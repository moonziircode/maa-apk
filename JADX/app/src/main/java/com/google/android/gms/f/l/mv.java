package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mv implements Parcelable.Creator<gh> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ gh createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        kl klVar = null;
        String strN = null;
        String strN2 = null;
        ll[] llVarArr = null;
        ij[] ijVarArr = null;
        String[] strArrT = null;
        de[] deVarArr = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    klVar = (kl) com.google.android.gms.common.internal.a.b.a(parcel, iA, kl.CREATOR);
                    break;
                case 3:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    llVarArr = (ll[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, ll.CREATOR);
                    break;
                case 6:
                    ijVarArr = (ij[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, ij.CREATOR);
                    break;
                case 7:
                    strArrT = com.google.android.gms.common.internal.a.b.t(parcel, iA);
                    break;
                case 8:
                    deVarArr = (de[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, de.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new gh(klVar, strN, strN2, llVarArr, ijVarArr, strArrT, deVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ gh[] newArray(int i) {
        return new gh[i];
    }
}
