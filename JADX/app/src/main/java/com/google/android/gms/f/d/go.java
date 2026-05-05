package com.google.android.gms.f.d;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public abstract class go extends ab implements gn {
    public go() {
        super("com.google.android.gms.clearcut.internal.IClearcutLoggerCallbacks");
    }

    @Override // com.google.android.gms.f.d.ab
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 1:
                a((Status) bc.a(parcel, Status.CREATOR));
                return true;
            case 2:
                b((Status) bc.a(parcel, Status.CREATOR));
                return true;
            case 3:
                a((Status) bc.a(parcel, Status.CREATOR), parcel.readLong());
                return true;
            case 4:
                c((Status) bc.a(parcel, Status.CREATOR));
                return true;
            case 5:
                b((Status) bc.a(parcel, Status.CREATOR), parcel.readLong());
                return true;
            case 6:
                a((Status) bc.a(parcel, Status.CREATOR), (com.google.android.gms.c.f[]) parcel.createTypedArray(com.google.android.gms.c.f.CREATOR));
                return true;
            case 7:
                a((DataHolder) bc.a(parcel, DataHolder.CREATOR));
                return true;
            case 8:
                a((Status) bc.a(parcel, Status.CREATOR), (com.google.android.gms.c.d) bc.a(parcel, com.google.android.gms.c.d.CREATOR));
                return true;
            case 9:
                b((Status) bc.a(parcel, Status.CREATOR), (com.google.android.gms.c.d) bc.a(parcel, com.google.android.gms.c.d.CREATOR));
                return true;
            default:
                return false;
        }
    }
}
