package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class bj extends ao implements bl {
    bj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.f.j.bl
    public final void a(String str, String str2, Bundle bundle, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, bundle);
        parcelA.writeLong(j);
        b(1, parcelA);
    }

    @Override // com.google.android.gms.f.j.bl
    public final int b() throws RemoteException {
        Parcel parcelA = a(2, a());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }
}
