package com.google.android.gms.location;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends com.google.android.gms.f.h.r implements w {
    public x() {
        super("com.google.android.gms.location.ILocationCallback");
    }

    public static w a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        return iInterfaceQueryLocalInterface instanceof w ? (w) iInterfaceQueryLocalInterface : new y(iBinder);
    }

    @Override // com.google.android.gms.f.h.r
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            a((LocationResult) com.google.android.gms.f.h.z.a(parcel, LocationResult.CREATOR));
        } else {
            if (i != 2) {
                return false;
            }
            a((LocationAvailability) com.google.android.gms.f.h.z.a(parcel, LocationAvailability.CREATOR));
        }
        return true;
    }
}
