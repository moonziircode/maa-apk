package com.google.android.gms.f.l;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ms implements Parcelable.Creator<mr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ mr createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        Point[] pointArr = null;
        ij ijVar = null;
        ll llVar = null;
        mm mmVar = null;
        mq mqVar = null;
        mp mpVar = null;
        jk jkVar = null;
        fg fgVar = null;
        gh ghVar = null;
        hi hiVar = null;
        byte[] bArrQ = null;
        int iF = 0;
        int iF2 = 0;
        boolean zC = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 3:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 6:
                    pointArr = (Point[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, Point.CREATOR);
                    break;
                case 7:
                    ijVar = (ij) com.google.android.gms.common.internal.a.b.a(parcel, iA, ij.CREATOR);
                    break;
                case 8:
                    llVar = (ll) com.google.android.gms.common.internal.a.b.a(parcel, iA, ll.CREATOR);
                    break;
                case 9:
                    mmVar = (mm) com.google.android.gms.common.internal.a.b.a(parcel, iA, mm.CREATOR);
                    break;
                case 10:
                    mqVar = (mq) com.google.android.gms.common.internal.a.b.a(parcel, iA, mq.CREATOR);
                    break;
                case 11:
                    mpVar = (mp) com.google.android.gms.common.internal.a.b.a(parcel, iA, mp.CREATOR);
                    break;
                case 12:
                    jkVar = (jk) com.google.android.gms.common.internal.a.b.a(parcel, iA, jk.CREATOR);
                    break;
                case 13:
                    fgVar = (fg) com.google.android.gms.common.internal.a.b.a(parcel, iA, fg.CREATOR);
                    break;
                case 14:
                    ghVar = (gh) com.google.android.gms.common.internal.a.b.a(parcel, iA, gh.CREATOR);
                    break;
                case 15:
                    hiVar = (hi) com.google.android.gms.common.internal.a.b.a(parcel, iA, hi.CREATOR);
                    break;
                case 16:
                    bArrQ = com.google.android.gms.common.internal.a.b.q(parcel, iA);
                    break;
                case 17:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new mr(iF, strN, strN2, iF2, pointArr, ijVar, llVar, mmVar, mqVar, mpVar, jkVar, fgVar, ghVar, hiVar, bArrQ, zC);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ mr[] newArray(int i) {
        return new mr[i];
    }
}
