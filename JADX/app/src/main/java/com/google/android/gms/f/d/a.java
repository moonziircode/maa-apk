package com.google.android.gms.f.d;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f5359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5360b;

    protected a(IBinder iBinder, String str) {
        this.f5359a = iBinder;
        this.f5360b = str;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f5360b);
        return parcelObtain;
    }

    protected final void a(int i, Parcel parcel) throws RemoteException {
        try {
            this.f5359a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.f5359a;
    }
}
