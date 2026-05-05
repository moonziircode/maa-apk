package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.R;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator<LocationRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 3600000;
        long jH2 = 600000;
        long jH3 = Long.MAX_VALUE;
        long jH4 = 0;
        int iF = R.styleable.AppCompatTheme_textAppearanceListItemSecondary;
        boolean zC = false;
        int iF2 = Reader.READ_DONE;
        float fJ = 0.0f;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            switch (com.google.android.gms.common.internal.a.b.a(iA)) {
                case 1:
                    iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 2:
                    jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 3:
                    jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 4:
                    zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
                    break;
                case 5:
                    jH3 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                case 6:
                    iF2 = com.google.android.gms.common.internal.a.b.f(parcel, iA);
                    break;
                case 7:
                    fJ = com.google.android.gms.common.internal.a.b.j(parcel, iA);
                    break;
                case 8:
                    jH4 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
                    break;
                default:
                    com.google.android.gms.common.internal.a.b.b(parcel, iA);
                    break;
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new LocationRequest(iF, jH, jH2, zC, jH3, iF2, fJ, jH4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ LocationRequest[] newArray(int i) {
        return new LocationRequest[i];
    }
}
