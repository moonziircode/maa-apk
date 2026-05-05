package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class r implements Parcelable.Creator<Status> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status[] newArray(int i) {
        return new Status[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Status createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        PendingIntent pendingIntent = null;
        com.google.android.gms.common.b bVar = null;
        int iF = 0;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 2) {
                strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
            } else if (iA2 == 3) {
                pendingIntent = (PendingIntent) com.google.android.gms.common.internal.a.b.a(parcel, iA, PendingIntent.CREATOR);
            } else if (iA2 == 4) {
                bVar = (com.google.android.gms.common.b) com.google.android.gms.common.internal.a.b.a(parcel, iA, com.google.android.gms.common.b.CREATOR);
            } else if (iA2 == 1000) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new Status(iF, iF2, strN, pendingIntent, bVar);
    }
}
