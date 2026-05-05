package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class ld implements Parcelable.Creator<le> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ le createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        int iF = 0;
        String[] strArrT = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 != 2) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strArrT = com.google.android.gms.common.internal.a.b.t(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new le(iF, strArrT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ le[] newArray(int i) {
        return new le[i];
    }
}
