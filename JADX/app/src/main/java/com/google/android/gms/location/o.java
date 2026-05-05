package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Parcelable.Creator<n> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        long jH = 50;
        long jH2 = Long.MAX_VALUE;
        boolean zC = true;
        float fJ = 0.0f;
        int iF = Reader.READ_DONE;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                zC = com.google.android.gms.common.internal.a.b.c(parcel, iA);
            } else if (iA2 == 2) {
                jH = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            } else if (iA2 == 3) {
                fJ = com.google.android.gms.common.internal.a.b.j(parcel, iA);
            } else if (iA2 == 4) {
                jH2 = com.google.android.gms.common.internal.a.b.h(parcel, iA);
            } else if (iA2 != 5) {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            } else {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new n(zC, jH, fJ, jH2, iF);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ n[] newArray(int i) {
        return new n[i];
    }
}
