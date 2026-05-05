package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator<d> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d[] newArray(int i) {
        return new d[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ d createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        LatLng latLng = null;
        String strN = null;
        String strN2 = null;
        IBinder iBinderO = null;
        float fJ = 0.0f;
        float fJ2 = 0.0f;
        boolean zC = false;
        boolean zC2 = false;
        boolean zC3 = false;
        float fJ3 = 0.0f;
        float fJ4 = 0.5f;
        float fJ5 = 0.0f;
        float fJ6 = 1.0f;
        float fJ7 = 0.0f;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    latLng = (LatLng) com.google.android.gms.common.internal.a.b.a(parcel, iA, LatLng.CREATOR);
                    break;
                case 3:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    strN2 = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 5:
                    iBinderO = com.google.android.gms.common.internal.a.b.o(parcel, iA);
                    break;
                case 6:
                    fJ = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 7:
                    fJ2 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 8:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 9:
                    zC2 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 10:
                    zC3 = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 11:
                    fJ3 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 12:
                    fJ4 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 13:
                    fJ5 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 14:
                    fJ6 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 15:
                    fJ7 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new d(latLng, strN, strN2, iBinderO, fJ, fJ2, zC, zC2, zC3, fJ3, fJ4, fJ5, fJ6, fJ7);
    }
}
