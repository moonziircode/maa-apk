package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class my implements Parcelable.Creator<jk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ jk createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        double dL = 0.0d;
        double dL2 = 0.0d;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                dL = com.google.android.gms.common.internal.a.b.l(parcel, iA);
            } else if (iA2 != 3) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                dL2 = com.google.android.gms.common.internal.a.b.l(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new jk(dL, dL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ jk[] newArray(int i) {
        return new jk[i];
    }
}
