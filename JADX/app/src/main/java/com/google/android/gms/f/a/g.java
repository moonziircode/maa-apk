package com.google.android.gms.f.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a implements e {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // com.google.android.gms.f.a.e
    public final String a() throws RemoteException {
        Parcel parcelA = a(1, l_());
        String string = parcelA.readString();
        parcelA.recycle();
        return string;
    }

    @Override // com.google.android.gms.f.a.e
    public final boolean a(boolean z) throws RemoteException {
        Parcel parcelL_ = l_();
        c.a(parcelL_, true);
        Parcel parcelA = a(2, parcelL_);
        boolean zA = c.a(parcelA);
        parcelA.recycle();
        return zA;
    }
}
