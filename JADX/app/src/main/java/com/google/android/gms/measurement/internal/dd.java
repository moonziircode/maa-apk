package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface dd extends IInterface {
    String a(kk kkVar) throws RemoteException;

    List<jz> a(kk kkVar, boolean z) throws RemoteException;

    List<c> a(String str, String str2, kk kkVar) throws RemoteException;

    List<c> a(String str, String str2, String str3) throws RemoteException;

    List<jz> a(String str, String str2, String str3, boolean z) throws RemoteException;

    List<jz> a(String str, String str2, boolean z, kk kkVar) throws RemoteException;

    void a(long j, String str, String str2, String str3) throws RemoteException;

    void a(Bundle bundle, kk kkVar) throws RemoteException;

    void a(c cVar) throws RemoteException;

    void a(c cVar, kk kkVar) throws RemoteException;

    void a(jz jzVar, kk kkVar) throws RemoteException;

    void a(u uVar, kk kkVar) throws RemoteException;

    void a(u uVar, String str, String str2) throws RemoteException;

    byte[] a(u uVar, String str) throws RemoteException;

    void b(kk kkVar) throws RemoteException;

    void c(kk kkVar) throws RemoteException;

    void d(kk kkVar) throws RemoteException;

    void e(kk kkVar) throws RemoteException;
}
