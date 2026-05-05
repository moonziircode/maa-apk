package com.google.android.gms.maps.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.google.android.gms.f.i.a implements a {
    l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
    }

    @Override // com.google.android.gms.maps.a.a
    public final com.google.android.gms.e.b a(LatLng latLng, float f) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, latLng);
        parcelO_.writeFloat(f);
        Parcel parcelA = a(9, parcelO_);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }
}
