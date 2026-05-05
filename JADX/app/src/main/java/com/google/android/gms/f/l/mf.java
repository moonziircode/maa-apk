package com.google.android.gms.f.l;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class mf extends ab implements mg {
    public mf() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
    }

    public static mg asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.mlkit.vision.barcode.aidls.IBarcodeScannerCreator");
        return iInterfaceQueryLocalInterface instanceof mg ? (mg) iInterfaceQueryLocalInterface : new me(iBinder);
    }

    @Override // com.google.android.gms.f.l.ab
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i != 1) {
            return false;
        }
        md mdVarNewBarcodeScanner = newBarcodeScanner(b.a.a(parcel.readStrongBinder()), (lt) bc.a(parcel, lt.CREATOR));
        parcel2.writeNoException();
        bc.a(parcel2, mdVarNewBarcodeScanner);
        return true;
    }
}
