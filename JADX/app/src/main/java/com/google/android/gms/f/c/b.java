package com.google.android.gms.f.c;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class b implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f5355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5356b;

    protected b(IBinder iBinder, String str) {
        this.f5355a = iBinder;
        this.f5356b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f5355a;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f5356b);
        return parcelObtain;
    }

    protected final void a(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f5355a.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
