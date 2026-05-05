package com.google.android.gms.f.b;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d implements h {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.auth.api.phone.internal.ISmsRetrieverApiService");
    }

    @Override // com.google.android.gms.f.b.h
    public final void a(j jVar) throws RemoteException {
        Parcel parcelA = a();
        f.a(parcelA, jVar);
        a(1, parcelA);
    }
}
