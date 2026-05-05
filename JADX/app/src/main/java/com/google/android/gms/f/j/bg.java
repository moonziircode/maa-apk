package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class bg extends ao implements bi {
    bg(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IBundleReceiver");
    }

    @Override // com.google.android.gms.f.j.bi
    public final void a(Bundle bundle) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        b(1, parcelA);
    }
}
