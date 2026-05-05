package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class na implements Parcelable.Creator<ll> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ll createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        int iF = 0;
        String strN = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 != 3) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ll(iF, strN);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ ll[] newArray(int i) {
        return new ll[i];
    }
}
