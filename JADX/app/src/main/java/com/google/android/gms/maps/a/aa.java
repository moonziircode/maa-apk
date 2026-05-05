package com.google.android.gms.maps.a;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public abstract class aa extends com.google.android.gms.f.i.b implements z {
    public aa() {
        super("com.google.android.gms.maps.internal.IOnCameraChangeListener");
    }

    @Override // com.google.android.gms.f.i.b
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        a((CameraPosition) com.google.android.gms.f.i.c.a(parcel, CameraPosition.CREATOR));
        parcel2.writeNoException();
        return true;
    }
}
