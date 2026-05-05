package com.google.android.gms.h.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ab;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator<l> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l[] newArray(int i) {
        return new l[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ l createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        int iF = 0;
        ab abVar = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                abVar = (ab) com.google.android.gms.common.internal.a.b.a(parcel, iA, ab.CREATOR);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new l(iF, abVar);
    }
}
