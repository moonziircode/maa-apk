package com.google.android.gms.f.l;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class mc extends ab implements md {
    public mc() {
        super("com.google.mlkit.vision.barcode.aidls.IBarcodeScanner");
    }

    @Override // com.google.android.gms.f.l.ab
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            b();
            parcel2.writeNoException();
        } else if (i == 2) {
            c();
            parcel2.writeNoException();
        } else {
            if (i != 3) {
                return false;
            }
            List<lr> listA = a(b.a.a(parcel.readStrongBinder()), (mn) bc.a(parcel, mn.CREATOR));
            parcel2.writeNoException();
            parcel2.writeTypedList(listA);
        }
        return true;
    }
}
