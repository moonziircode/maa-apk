package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class lu implements Parcelable.Creator<lt> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ lt createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            if (com.google.android.gms.common.internal.a.b.a(iA) != 1) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new lt(iF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ lt[] newArray(int i) {
        return new lt[i];
    }
}
