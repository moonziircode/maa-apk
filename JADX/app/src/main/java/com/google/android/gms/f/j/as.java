package com.google.android.gms.f.j;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class as extends ap implements at {
    public static at a(IBinder iBinder) {
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.finsky.externalreferrer.IGetInstallReferrerService");
        return iInterfaceQueryLocalInterface instanceof at ? (at) iInterfaceQueryLocalInterface : new ar(iBinder);
    }
}
