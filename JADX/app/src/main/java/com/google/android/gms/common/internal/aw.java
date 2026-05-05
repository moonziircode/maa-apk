package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class aw extends com.google.android.gms.f.f.b implements av {
    aw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // com.google.android.gms.common.internal.av
    public final boolean a(com.google.android.gms.common.x xVar, com.google.android.gms.e.b bVar) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, xVar);
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        Parcel parcelA = a(5, parcelC);
        boolean zA = com.google.android.gms.f.f.d.a(parcelA);
        parcelA.recycle();
        return zA;
    }
}
