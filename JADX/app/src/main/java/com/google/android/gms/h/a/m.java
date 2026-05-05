package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ac;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator<n> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n[] newArray(int i) {
        return new n[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        com.google.android.gms.common.b bVar = null;
        ac acVar = null;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                bVar = (com.google.android.gms.common.b) com.google.android.gms.common.internal.a.b.a(parcel, iA, com.google.android.gms.common.b.CREATOR);
            } else if (iA2 == 3) {
                acVar = (ac) com.google.android.gms.common.internal.a.b.a(parcel, iA, ac.CREATOR);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new n(iF, bVar, acVar);
    }
}
