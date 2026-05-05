package com.google.android.gms.f.l;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mb extends a implements md {
    mb(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.f.l.md
    public final List<lr> a(com.google.android.gms.e.b bVar, mn mnVar) throws RemoteException {
        Parcel parcelA = a();
        bc.a(parcelA, bVar);
        bc.a(parcelA, mnVar);
        Parcel parcelA2 = a(3, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(lr.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.f.l.md
    public final void b() throws RemoteException {
        b(1, a());
    }

    @Override // com.google.android.gms.f.l.md
    public final void c() throws RemoteException {
        b(2, a());
    }
}
