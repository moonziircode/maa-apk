package com.google.android.gms.f.h;

import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends a implements h {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.f.h.h
    public final Location a(String str) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        Parcel parcelA2 = a(21, parcelA);
        Location location = (Location) z.a(parcelA2, Location.CREATOR);
        parcelA2.recycle();
        return location;
    }

    @Override // com.google.android.gms.f.h.h
    public final void a(af afVar) throws RemoteException {
        Parcel parcelA = a();
        z.a(parcelA, afVar);
        b(75, parcelA);
    }

    @Override // com.google.android.gms.f.h.h
    public final void a(u uVar) throws RemoteException {
        Parcel parcelA = a();
        z.a(parcelA, uVar);
        b(59, parcelA);
    }

    @Override // com.google.android.gms.f.h.h
    public final void a(boolean z) throws RemoteException {
        Parcel parcelA = a();
        z.a(parcelA, z);
        b(12, parcelA);
    }
}
