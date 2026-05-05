package com.google.android.gms.f.d;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* JADX INFO: loaded from: classes.dex */
public interface gn extends IInterface {
    void a(Status status) throws RemoteException;

    void a(Status status, long j) throws RemoteException;

    void a(Status status, com.google.android.gms.c.d dVar) throws RemoteException;

    void a(Status status, com.google.android.gms.c.f[] fVarArr) throws RemoteException;

    void a(DataHolder dataHolder) throws RemoteException;

    void b(Status status) throws RemoteException;

    void b(Status status, long j) throws RemoteException;

    void b(Status status, com.google.android.gms.c.d dVar) throws RemoteException;

    void c(Status status) throws RemoteException;
}
