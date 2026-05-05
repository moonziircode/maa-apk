package com.google.android.gms.maps.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public final class x extends com.google.android.gms.f.i.a implements b {
    x(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IGoogleMapDelegate");
    }

    @Override // com.google.android.gms.maps.a.b
    public final CameraPosition a() throws RemoteException {
        Parcel parcelA = a(1, o_());
        CameraPosition cameraPosition = (CameraPosition) com.google.android.gms.f.i.c.a(parcelA, CameraPosition.CREATOR);
        parcelA.recycle();
        return cameraPosition;
    }

    @Override // com.google.android.gms.maps.a.b
    public final void a(com.google.android.gms.e.b bVar, int i, t tVar) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        parcelO_.writeInt(i);
        com.google.android.gms.f.i.c.a(parcelO_, tVar);
        b(7, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.b
    public final com.google.android.gms.f.i.h a(com.google.android.gms.maps.model.d dVar) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, dVar);
        Parcel parcelA = a(11, parcelO_);
        com.google.android.gms.f.i.h hVarA = com.google.android.gms.f.i.i.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return hVarA;
    }

    @Override // com.google.android.gms.maps.a.b
    public final boolean b() throws RemoteException {
        Parcel parcelA = a(21, o_());
        boolean zA = com.google.android.gms.f.i.c.a(parcelA);
        parcelA.recycle();
        return zA;
    }

    @Override // com.google.android.gms.maps.a.b
    public final f c() throws RemoteException {
        f qVar;
        Parcel parcelA = a(25, o_());
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            qVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
            if (iInterfaceQueryLocalInterface instanceof f) {
                qVar = (f) iInterfaceQueryLocalInterface;
            } else {
                qVar = new q(strongBinder);
            }
        }
        parcelA.recycle();
        return qVar;
    }

    @Override // com.google.android.gms.maps.a.b
    public final void a(z zVar) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, zVar);
        b(27, parcelO_);
    }
}
