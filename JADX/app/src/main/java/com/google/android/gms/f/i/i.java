package com.google.android.gms.f.i;

import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends b implements h {
    public static h a(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        if (iInterfaceQueryLocalInterface instanceof h) {
            return (h) iInterfaceQueryLocalInterface;
        }
        return new j(iBinder);
    }
}
