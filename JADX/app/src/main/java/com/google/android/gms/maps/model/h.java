package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Parcelable.Creator<CameraPosition> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition[] newArray(int i) {
        return new CameraPosition[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CameraPosition createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        float fJ = 0.0f;
        LatLng latLng = null;
        float fJ2 = 0.0f;
        float fJ3 = 0.0f;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 2) {
                latLng = (LatLng) com.google.android.gms.common.internal.a.b.a(parcel, iA, LatLng.CREATOR);
            } else if (iA2 == 3) {
                fJ = com.google.android.gms.common.internal.a.b.j(parcel, iA);
            } else if (iA2 == 4) {
                fJ2 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
            } else if (iA2 == 5) {
                fJ3 = com.google.android.gms.common.internal.a.b.j(parcel, iA);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new CameraPosition(latLng, fJ, fJ2, fJ3);
    }
}
