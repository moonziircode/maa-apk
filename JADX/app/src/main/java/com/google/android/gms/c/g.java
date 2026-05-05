package com.google.android.gms.c;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.f.d.gt;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Parcelable.Creator<f> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        gt gtVar = null;
        byte[] bArrQ = null;
        int[] iArrS = null;
        String[] strArrT = null;
        int[] iArrS2 = null;
        byte[][] bArrR = null;
        com.google.android.gms.g.a[] aVarArr = null;
        boolean zC = true;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    gtVar = (gt) com.google.android.gms.common.internal.a.b.a(parcel, iA, gt.CREATOR);
                    break;
                case 3:
                    bArrQ = com.google.android.gms.common.internal.a.b.q(parcel, iA);
                    break;
                case 4:
                    iArrS = com.google.android.gms.common.internal.a.b.s(parcel, iA);
                    break;
                case 5:
                    strArrT = com.google.android.gms.common.internal.a.b.t(parcel, iA);
                    break;
                case 6:
                    iArrS2 = com.google.android.gms.common.internal.a.b.s(parcel, iA);
                    break;
                case 7:
                    bArrR = com.google.android.gms.common.internal.a.b.r(parcel, iA);
                    break;
                case 8:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 9:
                    aVarArr = (com.google.android.gms.g.a[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, com.google.android.gms.g.a.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new f(gtVar, bArrQ, iArrS, strArrT, iArrS2, bArrR, zC, aVarArr);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ f[] newArray(int i) {
        return new f[i];
    }
}
