package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Parcelable.Creator<mq> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ mq createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 3) {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 4) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new mq(strN, strN2, iF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ mq[] newArray(int i) {
        return new mq[i];
    }
}
