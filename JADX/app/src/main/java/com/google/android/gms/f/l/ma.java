package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ma implements Parcelable.Creator<lk> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lk createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        double dL = 0.0d;
        double dL2 = 0.0d;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                dL = com.google.android.gms.common.internal.a.b.l(parcel, iA);
            } else if (iA2 != 2) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                dL2 = com.google.android.gms.common.internal.a.b.l(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lk(dL, dL2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lk[] newArray(int i) {
        return new lk[i];
    }
}
