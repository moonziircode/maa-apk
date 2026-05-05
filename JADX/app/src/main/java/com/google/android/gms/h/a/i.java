package com.google.android.gms.h.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.google.android.gms.f.c.b implements f {
    i(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.h.a.f
    public final void a(l lVar, d dVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.c.d.a(parcelA, lVar);
        com.google.android.gms.f.c.d.a(parcelA, dVar);
        a(12, parcelA);
    }
}
