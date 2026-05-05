package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator<b> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b[] newArray(int i) {
        return new b[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ b createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        PendingIntent pendingIntent = null;
        String strN = null;
        int iF = 0;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 3) {
                pendingIntent = (PendingIntent) com.google.android.gms.common.internal.a.b.a(parcel, iA, PendingIntent.CREATOR);
            } else if (iA2 == 4) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new b(iF, iF2, pendingIntent, strN);
    }
}
