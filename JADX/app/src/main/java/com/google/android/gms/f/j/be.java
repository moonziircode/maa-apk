package com.google.android.gms.f.j;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.e.b;

/* JADX INFO: loaded from: classes.dex */
public abstract class be extends ap implements bf {
    public be() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static bf asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        return iInterfaceQueryLocalInterface instanceof bf ? (bf) iInterfaceQueryLocalInterface : new bd(iBinder);
    }

    @Override // com.google.android.gms.f.j.ap
    protected final boolean a(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        bi bgVar;
        bi bgVar2 = null;
        bi bgVar3 = null;
        bi bgVar4 = null;
        bl bjVar = null;
        bl bjVar2 = null;
        bl bjVar3 = null;
        bi bgVar5 = null;
        bi bgVar6 = null;
        bi bgVar7 = null;
        bi bgVar8 = null;
        bi bgVar9 = null;
        bi bgVar10 = null;
        bn bmVar = null;
        bi bgVar11 = null;
        bi bgVar12 = null;
        bi bgVar13 = null;
        bi bgVar14 = null;
        switch (i) {
            case 1:
                initialize(b.a.a(parcel.readStrongBinder()), (bo) aq.a(parcel, bo.CREATOR), parcel.readLong());
                break;
            case 2:
                logEvent(parcel.readString(), parcel.readString(), (Bundle) aq.a(parcel, Bundle.CREATOR), aq.b(parcel), aq.b(parcel), parcel.readLong());
                break;
            case 3:
                String string = parcel.readString();
                String string2 = parcel.readString();
                Bundle bundle = (Bundle) aq.a(parcel, Bundle.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder == null) {
                    bgVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar = iInterfaceQueryLocalInterface instanceof bi ? (bi) iInterfaceQueryLocalInterface : new bg(strongBinder);
                }
                logEventAndBundle(string, string2, bundle, bgVar, parcel.readLong());
                break;
            case 4:
                setUserProperty(parcel.readString(), parcel.readString(), b.a.a(parcel.readStrongBinder()), aq.b(parcel), parcel.readLong());
                break;
            case 5:
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                boolean zB = aq.b(parcel);
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar2 = iInterfaceQueryLocalInterface2 instanceof bi ? (bi) iInterfaceQueryLocalInterface2 : new bg(strongBinder2);
                }
                getUserProperties(string3, string4, zB, bgVar2);
                break;
            case 6:
                String string5 = parcel.readString();
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar14 = iInterfaceQueryLocalInterface3 instanceof bi ? (bi) iInterfaceQueryLocalInterface3 : new bg(strongBinder3);
                }
                getMaxUserProperties(string5, bgVar14);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) aq.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) aq.a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar13 = iInterfaceQueryLocalInterface4 instanceof bi ? (bi) iInterfaceQueryLocalInterface4 : new bg(strongBinder4);
                }
                getConditionalUserProperties(string6, string7, bgVar13);
                break;
            case 11:
                setMeasurementEnabled(aq.b(parcel), parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case 13:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case 14:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(b.a.a(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case 16:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar12 = iInterfaceQueryLocalInterface5 instanceof bi ? (bi) iInterfaceQueryLocalInterface5 : new bg(strongBinder5);
                }
                getCurrentScreenName(bgVar12);
                break;
            case 17:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar11 = iInterfaceQueryLocalInterface6 instanceof bi ? (bi) iInterfaceQueryLocalInterface6 : new bg(strongBinder6);
                }
                getCurrentScreenClass(bgVar11);
                break;
            case 18:
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    bmVar = iInterfaceQueryLocalInterface7 instanceof bn ? (bn) iInterfaceQueryLocalInterface7 : new bm(strongBinder7);
                }
                setInstanceIdProvider(bmVar);
                break;
            case 19:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar10 = iInterfaceQueryLocalInterface8 instanceof bi ? (bi) iInterfaceQueryLocalInterface8 : new bg(strongBinder8);
                }
                getCachedAppInstanceId(bgVar10);
                break;
            case 20:
                IBinder strongBinder9 = parcel.readStrongBinder();
                if (strongBinder9 != null) {
                    IInterface iInterfaceQueryLocalInterface9 = strongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar9 = iInterfaceQueryLocalInterface9 instanceof bi ? (bi) iInterfaceQueryLocalInterface9 : new bg(strongBinder9);
                }
                getAppInstanceId(bgVar9);
                break;
            case 21:
                IBinder strongBinder10 = parcel.readStrongBinder();
                if (strongBinder10 != null) {
                    IInterface iInterfaceQueryLocalInterface10 = strongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar8 = iInterfaceQueryLocalInterface10 instanceof bi ? (bi) iInterfaceQueryLocalInterface10 : new bg(strongBinder10);
                }
                getGmpAppId(bgVar8);
                break;
            case 22:
                IBinder strongBinder11 = parcel.readStrongBinder();
                if (strongBinder11 != null) {
                    IInterface iInterfaceQueryLocalInterface11 = strongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar7 = iInterfaceQueryLocalInterface11 instanceof bi ? (bi) iInterfaceQueryLocalInterface11 : new bg(strongBinder11);
                }
                generateEventId(bgVar7);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(b.a.a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(b.a.a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(b.a.a(parcel.readStrongBinder()), (Bundle) aq.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(b.a.a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(b.a.a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 30:
                onActivityResumed(b.a.a(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 31:
                com.google.android.gms.e.b bVarA = b.a.a(parcel.readStrongBinder());
                IBinder strongBinder12 = parcel.readStrongBinder();
                if (strongBinder12 != null) {
                    IInterface iInterfaceQueryLocalInterface12 = strongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar6 = iInterfaceQueryLocalInterface12 instanceof bi ? (bi) iInterfaceQueryLocalInterface12 : new bg(strongBinder12);
                }
                onActivitySaveInstanceState(bVarA, bgVar6, parcel.readLong());
                break;
            case 32:
                Bundle bundle2 = (Bundle) aq.a(parcel, Bundle.CREATOR);
                IBinder strongBinder13 = parcel.readStrongBinder();
                if (strongBinder13 != null) {
                    IInterface iInterfaceQueryLocalInterface13 = strongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar5 = iInterfaceQueryLocalInterface13 instanceof bi ? (bi) iInterfaceQueryLocalInterface13 : new bg(strongBinder13);
                }
                performAction(bundle2, bgVar5, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), b.a.a(parcel.readStrongBinder()), b.a.a(parcel.readStrongBinder()), b.a.a(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder strongBinder14 = parcel.readStrongBinder();
                if (strongBinder14 != null) {
                    IInterface iInterfaceQueryLocalInterface14 = strongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    bjVar3 = iInterfaceQueryLocalInterface14 instanceof bl ? (bl) iInterfaceQueryLocalInterface14 : new bj(strongBinder14);
                }
                setEventInterceptor(bjVar3);
                break;
            case 35:
                IBinder strongBinder15 = parcel.readStrongBinder();
                if (strongBinder15 != null) {
                    IInterface iInterfaceQueryLocalInterface15 = strongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    bjVar2 = iInterfaceQueryLocalInterface15 instanceof bl ? (bl) iInterfaceQueryLocalInterface15 : new bj(strongBinder15);
                }
                registerOnMeasurementEventListener(bjVar2);
                break;
            case 36:
                IBinder strongBinder16 = parcel.readStrongBinder();
                if (strongBinder16 != null) {
                    IInterface iInterfaceQueryLocalInterface16 = strongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    bjVar = iInterfaceQueryLocalInterface16 instanceof bl ? (bl) iInterfaceQueryLocalInterface16 : new bj(strongBinder16);
                }
                unregisterOnMeasurementEventListener(bjVar);
                break;
            case 37:
                initForTests(aq.a(parcel));
                break;
            case 38:
                IBinder strongBinder17 = parcel.readStrongBinder();
                if (strongBinder17 != null) {
                    IInterface iInterfaceQueryLocalInterface17 = strongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar4 = iInterfaceQueryLocalInterface17 instanceof bi ? (bi) iInterfaceQueryLocalInterface17 : new bg(strongBinder17);
                }
                getTestFlag(bgVar4, parcel.readInt());
                break;
            case 39:
                setDataCollectionEnabled(aq.b(parcel));
                break;
            case 40:
                IBinder strongBinder18 = parcel.readStrongBinder();
                if (strongBinder18 != null) {
                    IInterface iInterfaceQueryLocalInterface18 = strongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    bgVar3 = iInterfaceQueryLocalInterface18 instanceof bi ? (bi) iInterfaceQueryLocalInterface18 : new bg(strongBinder18);
                }
                isDataCollectionEnabled(bgVar3);
                break;
            case 41:
            default:
                return false;
            case 42:
                setDefaultEventParameters((Bundle) aq.a(parcel, Bundle.CREATOR));
                break;
            case 43:
                clearMeasurementEnabled(parcel.readLong());
                break;
            case 44:
                setConsent((Bundle) aq.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 45:
                setConsentThirdParty((Bundle) aq.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
