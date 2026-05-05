package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public abstract class as extends com.google.android.gms.f.f.a implements aq {
    public as() {
        super("com.google.android.gms.common.internal.ICertData");
    }

    public static aq a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
        if (iInterfaceQueryLocalInterface instanceof aq) {
            return (aq) iInterfaceQueryLocalInterface;
        }
        return new ar(iBinder);
    }

    @Override // com.google.android.gms.f.f.a
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            com.google.android.gms.e.b bVarA = a();
            parcel2.writeNoException();
            com.google.android.gms.f.f.d.a(parcel2, bVarA);
        } else {
            if (i != 2) {
                return false;
            }
            int iB = b();
            parcel2.writeNoException();
            parcel2.writeInt(iB);
        }
        return true;
    }
}
