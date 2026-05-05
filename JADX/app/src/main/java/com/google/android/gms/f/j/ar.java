package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends ao implements at {
    ar(IBinder iBinder) {
        super(iBinder, "com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
    }

    @Override // com.google.android.gms.f.j.at
    public final Bundle a(Bundle bundle) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        Parcel parcelA2 = a(1, parcelA);
        Bundle bundle2 = (Bundle) aq.a(parcelA2, Bundle.CREATOR);
        parcelA2.recycle();
        return bundle2;
    }
}
