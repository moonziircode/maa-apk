package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ly implements Parcelable.Creator<li> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ li createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        String strN5 = null;
        String strN6 = null;
        String strN7 = null;
        String strN8 = null;
        String strN9 = null;
        String strN10 = null;
        String strN11 = null;
        String strN12 = null;
        String strN13 = null;
        String strN14 = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 2:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    strN4 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    strN5 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 6:
                    strN6 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 7:
                    strN7 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 8:
                    strN8 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 9:
                    strN9 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 10:
                    strN10 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 11:
                    strN11 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 12:
                    strN12 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 13:
                    strN13 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 14:
                    strN14 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new li(strN, strN2, strN3, strN4, strN5, strN6, strN7, strN8, strN9, strN10, strN11, strN12, strN13, strN14);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ li[] newArray(int i) {
        return new li[i];
    }
}
