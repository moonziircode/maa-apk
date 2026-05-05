package com.google.android.gms.f.l;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a implements j {
    h(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetectorCreator");
    }

    @Override // com.google.android.gms.f.l.j
    public final g a(com.google.android.gms.e.b bVar, e eVar) throws RemoteException {
        g gVar;
        Parcel parcelA = a();
        bc.a(parcelA, bVar);
        bc.a(parcelA, eVar);
        Parcel parcelA2 = a(1, parcelA);
        IBinder strongBinder = parcelA2.readStrongBinder();
        if (strongBinder == null) {
            gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.vision.barcode.internal.client.INativeBarcodeDetector");
            gVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(strongBinder);
        }
        parcelA2.recycle();
        return gVar;
    }
}
