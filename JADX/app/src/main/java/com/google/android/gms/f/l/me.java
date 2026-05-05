package com.google.android.gms.f.l;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class me extends a implements mg {
    me(IBinder iBinder) {
        super(iBinder, "com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    @Override // com.google.android.gms.f.l.mg
    public final md newBarcodeScanner(com.google.android.gms.e.b bVar, lt ltVar) throws RemoteException {
        md mbVar;
        Parcel parcelA = a();
        bc.a(parcelA, bVar);
        bc.a(parcelA, ltVar);
        Parcel parcelA2 = a(1, parcelA);
        IBinder strongBinder = parcelA2.readStrongBinder();
        if (strongBinder == null) {
            mbVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
            mbVar = iInterfaceQueryLocalInterface instanceof md ? (md) iInterfaceQueryLocalInterface : new mb(strongBinder);
        }
        parcelA2.recycle();
        return mbVar;
    }
}
