package com.google.android.gms.maps.a;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public final class w extends com.google.android.gms.f.i.a implements v {
    w(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.a.v
    public final c a(com.google.android.gms.e.b bVar) throws RemoteException {
        c yVar;
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        Parcel parcelA = a(2, parcelO_);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapFragmentDelegate");
            if (iInterfaceQueryLocalInterface instanceof c) {
                yVar = (c) iInterfaceQueryLocalInterface;
            } else {
                yVar = new y(strongBinder);
            }
        }
        parcelA.recycle();
        return yVar;
    }

    @Override // com.google.android.gms.maps.a.v
    public final a a() throws RemoteException {
        a lVar;
        Parcel parcelA = a(4, o_());
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            lVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            if (iInterfaceQueryLocalInterface instanceof a) {
                lVar = (a) iInterfaceQueryLocalInterface;
            } else {
                lVar = new l(strongBinder);
            }
        }
        parcelA.recycle();
        return lVar;
    }

    @Override // com.google.android.gms.maps.a.v
    public final com.google.android.gms.f.i.e b() throws RemoteException {
        Parcel parcelA = a(5, o_());
        com.google.android.gms.f.i.e eVarA = com.google.android.gms.f.i.f.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return eVarA;
    }

    @Override // com.google.android.gms.maps.a.v
    public final void a(com.google.android.gms.e.b bVar, int i) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        parcelO_.writeInt(i);
        b(6, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.v
    public final e b(com.google.android.gms.e.b bVar) throws RemoteException {
        e pVar;
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        Parcel parcelA = a(8, parcelO_);
        IBinder strongBinder = parcelA.readStrongBinder();
        if (strongBinder == null) {
            pVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate");
            if (iInterfaceQueryLocalInterface instanceof e) {
                pVar = (e) iInterfaceQueryLocalInterface;
            } else {
                pVar = new p(strongBinder);
            }
        }
        parcelA.recycle();
        return pVar;
    }
}
