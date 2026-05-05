package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class af implements Parcelable.Creator<ag> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ag[] newArray(int i) {
        return new ag[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ ag createFromParcel(Parcel parcel) {
        int iB = com.google.android.gms.common.internal.a.b.b(parcel);
        Bundle bundleP = null;
        com.google.android.gms.common.d[] dVarArr = null;
        f fVar = null;
        int iF = 0;
        while (parcel.dataPosition() < iB) {
            int iA = com.google.android.gms.common.internal.a.b.a(parcel);
            int iA2 = com.google.android.gms.common.internal.a.b.a(iA);
            if (iA2 == 1) {
                bundleP = com.google.android.gms.common.internal.a.b.p(parcel, iA);
            } else if (iA2 == 2) {
                dVarArr = (com.google.android.gms.common.d[]) com.google.android.gms.common.internal.a.b.b(parcel, iA, com.google.android.gms.common.d.CREATOR);
            } else if (iA2 == 3) {
                iF = com.google.android.gms.common.internal.a.b.f(parcel, iA);
            } else if (iA2 == 4) {
                fVar = (f) com.google.android.gms.common.internal.a.b.a(parcel, iA, f.CREATOR);
            } else {
                com.google.android.gms.common.internal.a.b.b(parcel, iA);
            }
        }
        com.google.android.gms.common.internal.a.b.v(parcel, iB);
        return new ag(bundleP, dVarArr, iF, fVar);
    }
}
