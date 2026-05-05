package com.google.android.gms.f.b;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class d implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f5350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5351b;

    protected d(IBinder iBinder, String str) {
        this.f5350a = iBinder;
        this.f5351b = str;
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f5350a;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f5351b);
        return parcelObtain;
    }

    protected final void a(int i, Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f5350a.transact(i, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }
}
