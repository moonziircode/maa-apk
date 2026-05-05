package com.google.android.gms.dynamite;

import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
public interface k extends IInterface {
    int a() throws RemoteException;

    int a(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException;

    com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, String str, int i) throws RemoteException;

    com.google.android.gms.e.b a(com.google.android.gms.e.b bVar, String str, int i, com.google.android.gms.e.b bVar2) throws RemoteException;

    int b(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException;

    com.google.android.gms.e.b b(com.google.android.gms.e.b bVar, String str, int i) throws RemoteException;

    com.google.android.gms.e.b c(com.google.android.gms.e.b bVar, String str, boolean z) throws RemoteException;
}
