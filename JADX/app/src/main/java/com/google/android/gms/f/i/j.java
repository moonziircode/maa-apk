package com.google.android.gms.f.i;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a implements h {
    j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.f.i.h
    public final boolean a(h hVar) throws RemoteException {
        Parcel parcelO_ = o_();
        c.a(parcelO_, hVar);
        Parcel parcelA = a(16, parcelO_);
        boolean zA = c.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // com.google.android.gms.f.i.h
    public final int m_() throws RemoteException {
        Parcel parcelA = a(17, o_());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }
}
