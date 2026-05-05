package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends com.google.android.gms.f.f.b implements aq {
    ar(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // com.google.android.gms.common.internal.aq
    public final com.google.android.gms.e.b a() throws RemoteException {
        Parcel parcelA = a(1, c());
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.common.internal.aq
    public final int b() throws RemoteException {
        Parcel parcelA = a(2, c());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }
}
