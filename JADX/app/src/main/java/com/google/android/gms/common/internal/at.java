package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class at extends com.google.android.gms.f.f.b implements m {
    at(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // com.google.android.gms.common.internal.m
    public final void a(int i, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelC = c();
        parcelC.writeInt(i);
        parcelC.writeStrongBinder(iBinder);
        com.google.android.gms.f.f.d.a(parcelC, bundle);
        b(1, parcelC);
    }

    @Override // com.google.android.gms.common.internal.m
    public final void a(int i, Bundle bundle) throws RemoteException {
        Parcel parcelC = c();
        parcelC.writeInt(i);
        com.google.android.gms.f.f.d.a(parcelC, bundle);
        b(2, parcelC);
    }

    @Override // com.google.android.gms.common.internal.m
    public final void a(int i, IBinder iBinder, ag agVar) throws RemoteException {
        Parcel parcelC = c();
        parcelC.writeInt(i);
        parcelC.writeStrongBinder(iBinder);
        com.google.android.gms.f.f.d.a(parcelC, agVar);
        b(3, parcelC);
    }
}
