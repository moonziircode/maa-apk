package com.google.android.gms.d;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
interface c extends IInterface {
    void a(Message message) throws RemoteException;

    public static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final IBinder f5270a;

        a(IBinder iBinder) {
            this.f5270a = iBinder;
        }

        @Override // com.google.android.gms.d.c
        public void a(Message message) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken("com.google.android.gms.iid.IMessengerCompat");
            parcelObtain.writeInt(1);
            message.writeToParcel(parcelObtain, 0);
            try {
                this.f5270a.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f5270a;
        }
    }
}
