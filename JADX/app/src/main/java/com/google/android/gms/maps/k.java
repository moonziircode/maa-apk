package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes.dex */
public final class k implements Parcelable.Creator<GoogleMapOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleMapOptions[] newArray(int i) {
        return new GoogleMapOptions[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ GoogleMapOptions createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        CameraPosition cameraPosition = null;
        Float fK = null;
        Float fK2 = null;
        LatLngBounds latLngBounds = null;
        byte bE = -1;
        byte bE2 = -1;
        int iF = 0;
        byte bE3 = -1;
        byte bE4 = -1;
        byte bE5 = -1;
        byte bE6 = -1;
        byte bE7 = -1;
        byte bE8 = -1;
        byte bE9 = -1;
        byte bE10 = -1;
        byte bE11 = -1;
        byte bE12 = -1;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    bE = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 3:
                    bE2 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 4:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 5:
                    cameraPosition = (CameraPosition) com.google.android.gms.common.internal.a.b.a(parcel, iA, CameraPosition.CREATOR);
                    break;
                case 6:
                    bE3 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 7:
                    bE4 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 8:
                    bE5 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 9:
                    bE6 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 10:
                    bE7 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 11:
                    bE8 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 12:
                    bE9 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 13:
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
                case 14:
                    bE10 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 15:
                    bE11 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 16:
                    fK = com.google.android.gms.common.internal.a.b.k(parcel, iA);
                    break;
                case 17:
                    fK2 = com.google.android.gms.common.internal.a.b.k(parcel, iA);
                    break;
                case 18:
                    latLngBounds = (LatLngBounds) com.google.android.gms.common.internal.a.b.a(parcel, iA, LatLngBounds.CREATOR);
                    break;
                case 19:
                    bE12 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new GoogleMapOptions(bE, bE2, iF, cameraPosition, bE3, bE4, bE5, bE6, bE7, bE8, bE9, bE10, bE11, fK, fK2, latLngBounds, bE12);
    }
}
