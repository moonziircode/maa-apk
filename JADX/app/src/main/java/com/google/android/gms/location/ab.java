package com.google.android.gms.location;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ab extends com.google.android.gms.f.h.a implements z {
    ab(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.ILocationListener");
    }

    @Override // com.google.android.gms.location.z
    public final void a(Location location) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.h.z.a(parcelA, location);
        c(1, parcelA);
    }
}
