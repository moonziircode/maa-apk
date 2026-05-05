package com.google.android.gms.f.i;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class f extends b implements e {
    public static e a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
        if (iInterfaceQueryLocalInterface instanceof e) {
            return (e) iInterfaceQueryLocalInterface;
        }
        return new g(iBinder);
    }
}
