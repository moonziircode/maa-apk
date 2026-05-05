package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator<mm> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ mm createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 != 3) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new mm(strN, strN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ mm[] newArray(int i) {
        return new mm[i];
    }
}
