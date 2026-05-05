package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public final class j extends com.google.android.gms.f.f.b implements k {
    j(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    @Override // com.google.android.gms.dynamite.k
    public final com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, String str, int i) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        Parcel parcelA = a(2, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.dynamite.k
    public final int a(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        com.google.android.gms.f.f.d.a(parcelC, z);
        Parcel parcelA = a(3, parcelC);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    @Override // com.google.android.gms.dynamite.k
    public final com.google.android.gms.e.b b(com.google.android.gms.e.b bVar, String str, int i) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        Parcel parcelA = a(4, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.dynamite.k
    public final int b(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        com.google.android.gms.f.f.d.a(parcelC, z);
        Parcel parcelA = a(5, parcelC);
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    @Override // com.google.android.gms.dynamite.k
    public final int a() throws RemoteException {
        Parcel parcelA = a(6, c());
        int i = parcelA.readInt();
        parcelA.recycle();
        return i;
    }

    @Override // com.google.android.gms.dynamite.k
    public final com.google.android.gms.e.b c(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        com.google.android.gms.f.f.d.a(parcelC, z);
        Parcel parcelA = a(7, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.dynamite.k
    public final com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, String str, int i, com.google.android.gms.e.b bVar2) throws RemoteException {
        Parcel parcelC = c();
        com.google.android.gms.f.f.d.a(parcelC, bVar);
        parcelC.writeString(str);
        parcelC.writeInt(i);
        com.google.android.gms.f.f.d.a(parcelC, bVar2);
        Parcel parcelA = a(8, parcelC);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }
}
