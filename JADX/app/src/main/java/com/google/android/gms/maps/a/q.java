package com.google.android.gms.maps.a;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class q extends com.google.android.gms.f.i.a implements f {
    q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.a.f
    public final void a(boolean z) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, z);
        b(2, parcelO_);
    }
}
