package com.google.android.gms.maps.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes.dex */
public final class y extends com.google.android.gms.f.i.a implements c {
    y(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapFragmentDelegate");
    }

    @Override // com.google.android.gms.maps.a.c
    public final void a(com.google.android.gms.e.b bVar, GoogleMapOptions googleMapOptions, Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        com.google.android.gms.f.i.c.a(parcelO_, googleMapOptions);
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        b(2, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.c
    public final void a(Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        b(3, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.c
    public final com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, com.google.android.gms.e.b bVar2, Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        com.google.android.gms.f.i.c.a(parcelO_, bVar2);
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        Parcel parcelA = a(4, parcelO_);
        com.google.android.gms.e.b bVarA = b.a.a(parcelA.readStrongBinder());
        parcelA.recycle();
        return bVarA;
    }

    @Override // com.google.android.gms.maps.a.c
    public final void a() throws RemoteException {
        b(5, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void b() throws RemoteException {
        b(6, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void c() throws RemoteException {
        b(7, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void d() throws RemoteException {
        b(8, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void e() throws RemoteException {
        b(9, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void b(Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        Parcel parcelA = a(10, parcelO_);
        if (parcelA.readInt() != 0) {
            bundle.readFromParcel(parcelA);
        }
        parcelA.recycle();
    }

    @Override // com.google.android.gms.maps.a.c
    public final void a(j jVar) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, jVar);
        b(12, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.c
    public final void f() throws RemoteException {
        b(15, o_());
    }

    @Override // com.google.android.gms.maps.a.c
    public final void g() throws RemoteException {
        b(16, o_());
    }
}
