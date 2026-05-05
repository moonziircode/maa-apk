package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator<l> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = -1;
        long jH2 = -1;
        int iF = 1;
        int iF2 = 1;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 3) {
                jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            } else if (iA2 != 4) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new l(iF, iF2, jH, jH2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l[] newArray(int i) {
        return new l[i];
    }
}
