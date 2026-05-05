package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class db extends com.google.android.gms.f.j.ao implements dd {
    db(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final String a(kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        Parcel parcelA2 = a(11, parcelA);
        String string = parcelA2.readString();
        parcelA2.recycle();
        return string;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(kk kkVar, boolean z) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        com.google.android.gms.f.j.aq.a(parcelA, z);
        Parcel parcelA2 = a(7, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(jz.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<c> a(String str, String str2, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        Parcel parcelA2 = a(16, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(c.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<c> a(String str, String str2, String str3) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        Parcel parcelA2 = a(17, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(c.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(String str, String str2, String str3, boolean z) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        com.google.android.gms.f.j.aq.a(parcelA, z);
        Parcel parcelA2 = a(15, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(jz.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final List<jz> a(String str, String str2, boolean z, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.f.j.aq.a(parcelA, z);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        Parcel parcelA2 = a(14, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelA2.createTypedArrayList(jz.CREATOR);
        parcelA2.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(long j, String str, String str2, String str3) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeLong(j);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        b(10, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(Bundle bundle, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, bundle);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(19, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(c cVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(c cVar, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, cVar);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(12, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(jz jzVar, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, jzVar);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(2, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(u uVar, kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, uVar);
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(1, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void a(u uVar, String str, String str2) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final byte[] a(u uVar, String str) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, uVar);
        parcelA.writeString(str);
        Parcel parcelA2 = a(9, parcelA);
        byte[] bArrCreateByteArray = parcelA2.createByteArray();
        parcelA2.recycle();
        return bArrCreateByteArray;
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void b(kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(4, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void c(kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(18, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void d(kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(20, parcelA);
    }

    @Override // com.google.android.gms.measurement.internal.dd
    public final void e(kk kkVar) throws RemoteException {
        Parcel parcelA = a();
        com.google.android.gms.f.j.aq.a(parcelA, kkVar);
        b(6, parcelA);
    }
}
