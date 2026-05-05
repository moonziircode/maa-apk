package com.google.android.gms.h.a;

import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public interface d extends IInterface {
    void a(Status status) throws RemoteException;

    void a(Status status, GoogleSignInAccount googleSignInAccount) throws RemoteException;

    void a(com.google.android.gms.common.b bVar, c cVar) throws RemoteException;

    void a(h hVar) throws RemoteException;

    void a(n nVar) throws RemoteException;

    void b(Status status) throws RemoteException;
}
