package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class bh extends ap implements bi {
    public bh() {
        super("com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.f.j.ap
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        a((Bundle) aq.a(parcel, Bundle.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
