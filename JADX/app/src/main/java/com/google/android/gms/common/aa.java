package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class aa implements Parcelable.Creator<x> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ x[] newArray(int i) {
        return new x[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ x createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        boolean zC = false;
        String strN = null;
        IBinder iBinderO = null;
        boolean zC2 = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 2) {
                iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
            } else if (iA2 == 3) {
                zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else if (iA2 == 4) {
                zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new x(strN, iBinderO, zC, zC2);
    }
}
