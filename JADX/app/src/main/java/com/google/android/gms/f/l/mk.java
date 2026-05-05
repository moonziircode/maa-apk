package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mk implements Parcelable.Creator<lp> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lp createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 2) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lp(strN, strN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lp[] newArray(int i) {
        return new lp[i];
    }
}
