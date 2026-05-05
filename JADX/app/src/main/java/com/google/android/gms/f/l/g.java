package com.google.android.gms.f.l;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
    }

    public final mr[] a(com.google.android.gms.e.b bVar, k kVar) throws RemoteException {
        Parcel parcelA = a();
        bc.a(parcelA, bVar);
        bc.a(parcelA, kVar);
        Parcel parcelA2 = a(1, parcelA);
        mr[] mrVarArr = (mr[]) parcelA2.createTypedArray(mr.CREATOR);
        parcelA2.recycle();
        return mrVarArr;
    }

    public final void b() throws RemoteException {
        b(3, a());
    }

    public final mr[] b(com.google.android.gms.e.b bVar, k kVar) throws RemoteException {
        Parcel parcelA = a();
        bc.a(parcelA, bVar);
        bc.a(parcelA, kVar);
        Parcel parcelA2 = a(2, parcelA);
        mr[] mrVarArr = (mr[]) parcelA2.createTypedArray(mr.CREATOR);
        parcelA2.recycle();
        return mrVarArr;
    }
}
