package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Parcelable.Creator<StreetViewPanoramaOptions> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOptions[] newArray(int i) {
        return new StreetViewPanoramaOptions[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ StreetViewPanoramaOptions createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        StreetViewPanoramaCamera streetViewPanoramaCamera = null;
        String strN = null;
        LatLng latLng = null;
        Integer numG = null;
        com.google.android.gms.maps.model.g gVar = null;
        byte bE = 0;
        byte bE2 = 0;
        byte bE3 = 0;
        byte bE4 = 0;
        byte bE5 = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 2:
                    streetViewPanoramaCamera = (StreetViewPanoramaCamera) com.google.android.gms.common.internal.a.b.a(parcel, iA, StreetViewPanoramaCamera.CREATOR);
                    break;
                case 3:
                    strN = com.google.android.gms.common.internal.a.b.n(parcel, iA);
                    break;
                case 4:
                    latLng = (LatLng) com.google.android.gms.common.internal.a.b.a(parcel, iA, LatLng.CREATOR);
                    break;
                case 5:
                    numG = com.google.android.gms.common.internal.a.b.g(parcel, iA);
                    break;
                case 6:
                    bE = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 7:
                    bE2 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 8:
                    bE3 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 9:
                    bE4 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 10:
                    bE5 = com.google.android.gms.common.internal.a.b.e(parcel, iA);
                    break;
                case 11:
                    gVar = (com.google.android.gms.maps.model.g) com.google.android.gms.common.internal.a.b.a(parcel, iA, com.google.android.gms.maps.model.g.CREATOR);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new StreetViewPanoramaOptions(streetViewPanoramaCamera, strN, latLng, numG, bE, bE2, bE3, bE4, bE5, gVar);
    }
}
