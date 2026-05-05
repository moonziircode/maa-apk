package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bd extends ao implements bf {
    bd(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // com.google.android.gms.f.j.bf
    public final void beginAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeLong(j);
        b(23, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, bundle);
        b(9, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void clearMeasurementEnabled(long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeLong(j);
        b(43, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void endAdUnitExposure(String str, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeLong(j);
        b(24, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void generateEventId(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(22, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getAppInstanceId(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(20, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getCachedAppInstanceId(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(19, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getConditionalUserProperties(String str, String str2, bi biVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, biVar);
        b(10, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getCurrentScreenClass(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(17, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getCurrentScreenName(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(16, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getGmpAppId(bi biVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        b(21, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getMaxUserProperties(String str, bi biVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        aq.a(parcelA, biVar);
        b(6, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getTestFlag(bi biVar, int i) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, biVar);
        parcelA.writeInt(i);
        b(38, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void getUserProperties(String str, String str2, boolean z, bi biVar) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, z);
        aq.a(parcelA, biVar);
        b(5, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void initForTests(Map map) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.f.j.bf
    public final void initialize(com.google.android.gms.e.b bVar, bo boVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        aq.a(parcelA, boVar);
        parcelA.writeLong(j);
        b(1, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void isDataCollectionEnabled(bi biVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.f.j.bf
    public final void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, bundle);
        aq.a(parcelA, z);
        aq.a(parcelA, z2);
        parcelA.writeLong(j);
        b(2, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void logEventAndBundle(String str, String str2, Bundle bundle, bi biVar, long j) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.f.j.bf
    public final void logHealthData(int i, String str, com.google.android.gms.e.b bVar, com.google.android.gms.e.b bVar2, com.google.android.gms.e.b bVar3) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeInt(5);
        parcelA.writeString(str);
        aq.a(parcelA, bVar);
        aq.a(parcelA, bVar2);
        aq.a(parcelA, bVar3);
        b(33, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityCreated(com.google.android.gms.e.b bVar, Bundle bundle, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        aq.a(parcelA, bundle);
        parcelA.writeLong(j);
        b(27, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityDestroyed(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeLong(j);
        b(28, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityPaused(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeLong(j);
        b(29, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityResumed(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeLong(j);
        b(30, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivitySaveInstanceState(com.google.android.gms.e.b bVar, bi biVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        aq.a(parcelA, biVar);
        parcelA.writeLong(j);
        b(31, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityStarted(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeLong(j);
        b(25, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void onActivityStopped(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeLong(j);
        b(26, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void performAction(Bundle bundle, bi biVar, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        aq.a(parcelA, biVar);
        parcelA.writeLong(j);
        b(32, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void registerOnMeasurementEventListener(bl blVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, blVar);
        b(35, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void resetAnalyticsData(long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeLong(j);
        b(12, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        parcelA.writeLong(j);
        b(8, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setConsent(Bundle bundle, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        parcelA.writeLong(j);
        b(44, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        parcelA.writeLong(j);
        b(45, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setCurrentScreen(com.google.android.gms.e.b bVar, String str, String str2, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bVar);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeLong(j);
        b(15, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setDataCollectionEnabled(boolean z) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, z);
        b(39, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setDefaultEventParameters(Bundle bundle) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, bundle);
        b(42, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setEventInterceptor(bl blVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, blVar);
        b(34, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setInstanceIdProvider(bn bnVar) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, z);
        parcelA.writeLong(j);
        b(11, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setMinimumSessionDuration(long j) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setSessionTimeoutDuration(long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeLong(j);
        b(14, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setUserId(String str, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeLong(j);
        b(7, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void setUserProperty(String str, String str2, com.google.android.gms.e.b bVar, boolean z, long j) throws RemoteException {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        aq.a(parcelA, bVar);
        aq.a(parcelA, z);
        parcelA.writeLong(j);
        b(4, parcelA);
    }

    @Override // com.google.android.gms.f.j.bf
    public final void unregisterOnMeasurementEventListener(bl blVar) throws RemoteException {
        Parcel parcelA = a();
        aq.a(parcelA, blVar);
        b(36, parcelA);
    }
}
