package com.google.android.gms.maps.a;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class u extends com.google.android.gms.f.i.b implements t {
    public u() {
        super("com.google.android.gms.maps.internal.ICancelableCallback");
    }

    @Override // com.google.android.gms.f.i.b
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            a();
        } else {
            if (i != 2) {
                return false;
            }
            b();
        }
        parcel2.writeNoException();
        return true;
    }
}
