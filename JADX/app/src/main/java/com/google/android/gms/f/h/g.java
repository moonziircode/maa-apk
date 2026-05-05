package com.google.android.gms.f.h;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a implements e {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IFusedLocationProviderCallback");
    }

    @Override // com.google.android.gms.f.h.e
    public final void a(b bVar) throws RemoteException {
        Parcel parcelA = a();
        z.a(parcelA, bVar);
        c(1, parcelA);
    }
}
