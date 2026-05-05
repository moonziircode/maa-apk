package com.google.android.gms.f.d;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class gq extends a implements gp {
    gq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.clearcut.internal.IClearcutLoggerService");
    }

    @Override // com.google.android.gms.f.d.gp
    public final void a(gn gnVar, com.google.android.gms.c.f fVar) throws RemoteException {
        Parcel parcelA = a();
        bc.a(parcelA, gnVar);
        bc.a(parcelA, fVar);
        a(1, parcelA);
    }
}
