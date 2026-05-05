package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ae implements Parcelable.Creator<ac> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ac[] newArray(int i) {
        return new ac[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ac createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        IBinder iBinderO = null;
        com.google.android.gms.common.b bVar = null;
        int iF = 0;
        boolean zC = false;
        boolean zC2 = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
            } else if (iA2 == 3) {
                bVar = (com.google.android.gms.common.b) com.google.android.gms.common.internal.a.b.a(parcel, iA, com.google.android.gms.common.b.CREATOR);
            } else if (iA2 == 4) {
                zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else if (iA2 == 5) {
                zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ac(iF, iBinderO, bVar, zC, zC2);
    }
}
