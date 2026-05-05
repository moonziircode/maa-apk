package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface bf extends IInterface {
    void beginAdUnitExposure(String str, long j) throws RemoteException;

    void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException;

    void clearMeasurementEnabled(long j) throws RemoteException;

    void endAdUnitExposure(String str, long j) throws RemoteException;

    void generateEventId(bi biVar) throws RemoteException;

    void getAppInstanceId(bi biVar) throws RemoteException;

    void getCachedAppInstanceId(bi biVar) throws RemoteException;

    void getConditionalUserProperties(String str, String str2, bi biVar) throws RemoteException;

    void getCurrentScreenClass(bi biVar) throws RemoteException;

    void getCurrentScreenName(bi biVar) throws RemoteException;

    void getGmpAppId(bi biVar) throws RemoteException;

    void getMaxUserProperties(String str, bi biVar) throws RemoteException;

    void getTestFlag(bi biVar, int i) throws RemoteException;

    void getUserProperties(String str, String str2, boolean z, bi biVar) throws RemoteException;

    void initForTests(Map map) throws RemoteException;

    void initialize(com.google.android.gms.e.b bVar, bo boVar, long j) throws RemoteException;

    void isDataCollectionEnabled(bi biVar) throws RemoteException;

    void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException;

    void logEventAndBundle(String str, String str2, Bundle bundle, bi biVar, long j) throws RemoteException;

    void logHealthData(int i, String str, com.google.android.gms.e.b bVar, com.google.android.gms.e.b bVar2, com.google.android.gms.e.b bVar3) throws RemoteException;

    void onActivityCreated(com.google.android.gms.e.b bVar, Bundle bundle, long j) throws RemoteException;

    void onActivityDestroyed(com.google.android.gms.e.b bVar, long j) throws RemoteException;

    void onActivityPaused(com.google.android.gms.e.b bVar, long j) throws RemoteException;

    void onActivityResumed(com.google.android.gms.e.b bVar, long j) throws RemoteException;

    void onActivitySaveInstanceState(com.google.android.gms.e.b bVar, bi biVar, long j) throws RemoteException;

    void onActivityStarted(com.google.android.gms.e.b bVar, long j) throws RemoteException;

    void onActivityStopped(com.google.android.gms.e.b bVar, long j) throws RemoteException;

    void performAction(Bundle bundle, bi biVar, long j) throws RemoteException;

    void registerOnMeasurementEventListener(bl blVar) throws RemoteException;

    void resetAnalyticsData(long j) throws RemoteException;

    void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException;

    void setConsent(Bundle bundle, long j) throws RemoteException;

    void setConsentThirdParty(Bundle bundle, long j) throws RemoteException;

    void setCurrentScreen(com.google.android.gms.e.b bVar, String str, String str2, long j) throws RemoteException;

    void setDataCollectionEnabled(boolean z) throws RemoteException;

    void setDefaultEventParameters(Bundle bundle) throws RemoteException;

    void setEventInterceptor(bl blVar) throws RemoteException;

    void setInstanceIdProvider(bn bnVar) throws RemoteException;

    void setMeasurementEnabled(boolean z, long j) throws RemoteException;

    void setMinimumSessionDuration(long j) throws RemoteException;

    void setSessionTimeoutDuration(long j) throws RemoteException;

    void setUserId(String str, long j) throws RemoteException;

    void setUserProperty(String str, String str2, com.google.android.gms.e.b bVar, boolean z, long j) throws RemoteException;

    void unregisterOnMeasurementEventListener(bl blVar) throws RemoteException;
}
