package com.google.android.gms.maps.a;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes.dex */
public final class p extends com.google.android.gms.f.i.a implements e {
    p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate");
    }

    @Override // com.google.android.gms.maps.a.e
    public final void a(com.google.android.gms.e.b bVar, StreetViewPanoramaOptions streetViewPanoramaOptions, Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bVar);
        com.google.android.gms.f.i.c.a(parcelO_, streetViewPanoramaOptions);
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        b(2, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.e
    public final void a(Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        b(3, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.e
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

    @Override // com.google.android.gms.maps.a.e
    public final void a() throws RemoteException {
        b(5, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void b() throws RemoteException {
        b(6, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void c() throws RemoteException {
        b(7, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void d() throws RemoteException {
        b(8, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void e() throws RemoteException {
        b(9, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void b(Bundle bundle) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, bundle);
        Parcel parcelA = a(10, parcelO_);
        if (parcelA.readInt() != 0) {
            bundle.readFromParcel(parcelA);
        }
        parcelA.recycle();
    }

    @Override // com.google.android.gms.maps.a.e
    public final void a(m mVar) throws RemoteException {
        Parcel parcelO_ = o_();
        com.google.android.gms.f.i.c.a(parcelO_, mVar);
        b(12, parcelO_);
    }

    @Override // com.google.android.gms.maps.a.e
    public final void f() throws RemoteException {
        b(13, o_());
    }

    @Override // com.google.android.gms.maps.a.e
    public final void g() throws RemoteException {
        b(14, o_());
    }
}
