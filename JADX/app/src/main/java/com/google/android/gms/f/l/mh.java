package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mh implements Parcelable.Creator<lm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lm createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        String strN5 = null;
        String strN6 = null;
        String strN7 = null;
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
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lm(strN, strN2, strN3, strN4, strN5, strN6, strN7);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lm[] newArray(int i) {
        return new lm[i];
    }
}
