package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Parcelable.Creator<u> {
    static void a(u uVar, Parcel parcel, int i) {
        int iA = com.google.android.gms.common.internal.a.c.a(parcel);
        com.google.android.gms.common.internal.a.c.a(parcel, 2, uVar.f8183a, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 3, (Parcelable) uVar.f8184b, i, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 4, uVar.f8185c, false);
        com.google.android.gms.common.internal.a.c.a(parcel, 5, uVar.f8186d);
        com.google.android.gms.common.internal.a.c.a(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ u createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        s sVar = null;
        String strN2 = null;
        long jH = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 3) {
                sVar = (s) com.google.android.gms.common.internal.a.b.a(parcel, iA, s.CREATOR);
            } else if (iA2 == 4) {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 5) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new u(strN, sVar, strN2, jH);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ u[] newArray(int i) {
        return new u[i];
    }
}
