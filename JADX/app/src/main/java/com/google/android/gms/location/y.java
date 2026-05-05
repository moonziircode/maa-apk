package com.google.android.gms.location;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class y extends com.google.android.gms.f.h.a implements w {
    y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.ILocationCallback");
    }

    @Override // com.google.android.gms.location.w
    public final void a(LocationAvailability locationAvailability) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.h.z.a(parcelA, locationAvailability);
        c(2, parcelA);
    }

    @Override // com.google.android.gms.location.w
    public final void a(LocationResult locationResult) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.h.z.a(parcelA, locationResult);
        c(1, parcelA);
    }
}
