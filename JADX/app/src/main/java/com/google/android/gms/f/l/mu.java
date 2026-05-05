package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class mu implements Parcelable.Creator<fg> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ fg createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        String strN = null;
        String strN2 = null;
        String strN3 = null;
        String strN4 = null;
        String strN5 = null;
        ef efVar = null;
        ef efVar2 = null;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 3:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    strN3 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    strN4 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 6:
                    strN5 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 7:
                    efVar = (ef) com.google.android.gms.common.internal.a.b.a(parcel, iA, ef.CREATOR);
                    break;
                case 8:
                    efVar2 = (ef) com.google.android.gms.common.internal.a.b.a(parcel, iA, ef.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new fg(strN, strN2, strN3, strN4, strN5, efVar, efVar2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ fg[] newArray(int i) {
        return new fg[i];
    }
}
