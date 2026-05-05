package com.google.android.gms.f.h;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ag implements Parcelable.Creator<af> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ af createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        ad adVar = null;
        IBinder iBinderO = null;
        IBinder iBinderO2 = null;
        int iF = 1;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                adVar = (ad) com.google.android.gms.common.internal.a.b.a(parcel, iA, ad.CREATOR);
            } else if (iA2 == 3) {
                iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
            } else if (iA2 != 4) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                iBinderO2 = com.google.android.gms.common.internal.a.b.o(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new af(iF, adVar, iBinderO, iBinderO2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ af[] newArray(int i) {
        return new af[i];
    }
}
