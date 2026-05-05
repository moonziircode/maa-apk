package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mt implements Parcelable.Creator<ef> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ef createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        int iF4 = 0;
        int iF5 = 0;
        int iF6 = 0;
        boolean zC = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 3:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 4:
                    iF3 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 5:
                    iF4 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 6:
                    iF5 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 7:
                    iF6 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 8:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 9:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ef(iF, iF2, iF3, iF4, iF5, iF6, zC, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ef[] newArray(int i) {
        return new ef[i];
    }
}
