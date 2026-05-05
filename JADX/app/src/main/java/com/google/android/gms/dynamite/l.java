package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public final class l extends com.google.android.gms.f.f.b implements m {
    l(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    @Override // com.google.android.gms.dynamite.m
    public final com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, String str, int i, com.google.android.gms.e.b bVar2) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        com.google.android.gms.f.f.d.a(parcelC, bVar2);
        Parcel parcelA = a(2, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.dynamite.m
    public final com.google.android.gms.e.b b(com.google.android.gms.e.b bVar, String str, int i, com.google.android.gms.e.b bVar2) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        com.google.android.gms.f.f.d.a(parcelC, bVar2);
        Parcel parcelA = a(3, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }
}
