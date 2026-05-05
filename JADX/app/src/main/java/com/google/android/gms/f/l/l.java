package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable.Creator<k> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ k createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 0;
        int iF = 0;
        int iF2 = 0;
        int iF3 = 0;
        int iF4 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 3) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 4) {
                iF3 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 5) {
                jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            } else if (iA2 != 6) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                iF4 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new k(iF, iF2, iF3, jH, iF4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ k[] newArray(int i) {
        return new k[i];
    }
}
