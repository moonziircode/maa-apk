package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mj implements Parcelable.Creator<lo> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lo createFromParcel(Parcel parcel) {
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
        return new lo(strN, strN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lo[] newArray(int i) {
        return new lo[i];
    }
}
