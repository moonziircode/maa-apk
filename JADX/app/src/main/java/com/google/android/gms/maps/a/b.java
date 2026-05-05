package com.google.android.gms.maps.a;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: loaded from: classes.dex */
public interface b extends IInterface {
    com.google.android.gms.f.i.h a(com.google.android.gms.maps.model.d dVar) throws RemoteException;

    CameraPosition a() throws RemoteException;

    void a(com.google.android.gms.e.b bVar, int i, t tVar) throws RemoteException;

    void a(z zVar) throws RemoteException;

    boolean b() throws RemoteException;

    f c() throws RemoteException;
}
