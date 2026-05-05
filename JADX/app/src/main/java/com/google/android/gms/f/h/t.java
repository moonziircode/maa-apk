package com.google.android.gms.f.h;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Parcelable.Creator<s> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ s createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        List<com.google.android.gms.common.internal.d> listC = s.f5798a;
        LocationRequest locationRequest = null;
        String strN = null;
        String strN2 = null;
        boolean zC = false;
        boolean zC2 = false;
        boolean zC3 = false;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 != 1) {
                switch (iA2) {
                    case 5:
                        listC = com.google.android.gms.common.internal.a.b.c(parcel, iA, com.google.android.gms.common.internal.d.CREATOR);
                        break;
                    case 6:
                        strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                        break;
                    case 7:
                        zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                        break;
                    case 8:
                        zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                        break;
                    case 9:
                        zC3 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                        break;
                    case 10:
                        strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                        break;
                    default:
                        com.google.android.gms.common.internal.a.b.b(parcel, iA);
                        break;
                }
            } else {
                locationRequest = (LocationRequest) com.google.android.gms.common.internal.a.b.a(parcel, iA, LocationRequest.CREATOR);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new s(locationRequest, listC, strN, zC, zC2, zC3, strN2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ s[] newArray(int i) {
        return new s[i];
    }
}
