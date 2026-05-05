package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator<DataHolder> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder[] newArray(int i) {
        return new DataHolder[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ DataHolder createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String[] strArrT = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundleP = null;
        int iF = 0;
        int iF2 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                strArrT = com.google.android.gms.common.internal.a.b.t(parcel, iA);
            } else if (iA2 == 2) {
                cursorWindowArr = (CursorWindow[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, CursorWindow.CREATOR);
            } else if (iA2 == 3) {
                iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 4) {
                bundleP = com.google.android.gms.common.internal.a.b.p(parcel, iA);
            } else if (iA2 == 1000) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        DataHolder dataHolder = new DataHolder(iF, strArrT, cursorWindowArr, iF2, bundleP);
        dataHolder.a();
        return dataHolder;
    }
}
