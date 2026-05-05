package com.google.android.gms.f.l;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ls implements Parcelable.Creator<lr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lr createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        byte[] bArrQ = null;
        Point[] pointArr = null;
        lj ljVar = null;
        ln lnVar = null;
        lo loVar = null;
        lq lqVar = null;
        lp lpVar = null;
        lk lkVar = null;
        lg lgVar = null;
        lh lhVar = null;
        li liVar = null;
        int iF = 0;
        int iF2 = 0;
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
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    bArrQ = com.google.android.gms.common.internal.a.b.q(parcel, iA);
                    break;
                case 5:
                    pointArr = (Point[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, Point.CREATOR);
                    break;
                case 6:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 7:
                    ljVar = (lj) com.google.android.gms.common.internal.a.b.a(parcel, iA, lj.CREATOR);
                    break;
                case 8:
                    lnVar = (ln) com.google.android.gms.common.internal.a.b.a(parcel, iA, ln.CREATOR);
                    break;
                case 9:
                    loVar = (lo) com.google.android.gms.common.internal.a.b.a(parcel, iA, lo.CREATOR);
                    break;
                case 10:
                    lqVar = (lq) com.google.android.gms.common.internal.a.b.a(parcel, iA, lq.CREATOR);
                    break;
                case 11:
                    lpVar = (lp) com.google.android.gms.common.internal.a.b.a(parcel, iA, lp.CREATOR);
                    break;
                case 12:
                    lkVar = (lk) com.google.android.gms.common.internal.a.b.a(parcel, iA, lk.CREATOR);
                    break;
                case 13:
                    lgVar = (lg) com.google.android.gms.common.internal.a.b.a(parcel, iA, lg.CREATOR);
                    break;
                case 14:
                    lhVar = (lh) com.google.android.gms.common.internal.a.b.a(parcel, iA, lh.CREATOR);
                    break;
                case 15:
                    liVar = (li) com.google.android.gms.common.internal.a.b.a(parcel, iA, li.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lr(iF, strN, strN2, bArrQ, pointArr, iF2, ljVar, lnVar, loVar, lqVar, lpVar, lkVar, lgVar, lhVar, liVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lr[] newArray(int i) {
        return new lr[i];
    }
}
