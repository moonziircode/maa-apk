package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.f.j.nd;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public class AppMeasurementDynamiteService extends com.google.android.gms.f.j.be {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ey f7583a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Integer, ga> f7584b = new androidx.b.a();

    @EnsuresNonNull({"scion"})
    private final void a() {
        if (this.f7583a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    private final void a(com.google.android.gms.f.j.bi biVar, String str) {
        a();
        this.f7583a.u().a(biVar, str);
    }

    @Override // com.google.android.gms.f.j.bf
    public void beginAdUnitExposure(String str, long j) throws RemoteException {
        a();
        this.f7583a.d().a(str, j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        a();
        this.f7583a.p().a(str, str2, bundle);
    }

    @Override // com.google.android.gms.f.j.bf
    public void clearMeasurementEnabled(long j) throws RemoteException {
        a();
        this.f7583a.p().a((Boolean) null);
    }

    @Override // com.google.android.gms.f.j.bf
    public void endAdUnitExposure(String str, long j) throws RemoteException {
        a();
        this.f7583a.d().b(str, j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void generateEventId(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        long jG = this.f7583a.u().g();
        a();
        this.f7583a.u().a(biVar, jG);
    }

    @Override // com.google.android.gms.f.j.bf
    public void getAppInstanceId(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        this.f7583a.z_().b(new gh(this, biVar));
    }

    @Override // com.google.android.gms.f.j.bf
    public void getCachedAppInstanceId(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        a(biVar, this.f7583a.p().o());
    }

    @Override // com.google.android.gms.f.j.bf
    public void getConditionalUserProperties(String str, String str2, com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        this.f7583a.z_().b(new kg(this, biVar, str, str2));
    }

    @Override // com.google.android.gms.f.j.bf
    public void getCurrentScreenClass(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        a(biVar, this.f7583a.p().p());
    }

    @Override // com.google.android.gms.f.j.bf
    public void getCurrentScreenName(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        a(biVar, this.f7583a.p().q());
    }

    @Override // com.google.android.gms.f.j.bf
    public void getGmpAppId(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        String strA;
        a();
        hc hcVarP = this.f7583a.p();
        if (hcVarP.s.v() != null) {
            strA = hcVarP.s.v();
        } else {
            try {
                strA = hj.a(hcVarP.s.O_(), "google_app_id", hcVarP.s.y());
            } catch (IllegalStateException e) {
                hcVarP.s.y_().K_().a("getGoogleAppId failed with exception", e);
                strA = null;
            }
        }
        a(biVar, strA);
    }

    @Override // com.google.android.gms.f.j.bf
    public void getMaxUserProperties(String str, com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        this.f7583a.p().a(str);
        a();
        this.f7583a.u().a(biVar, 25);
    }

    @Override // com.google.android.gms.f.j.bf
    public void getTestFlag(com.google.android.gms.f.j.bi biVar, int i) throws RemoteException {
        a();
        if (i == 0) {
            this.f7583a.u().a(biVar, this.f7583a.p().r());
            return;
        }
        if (i == 1) {
            this.f7583a.u().a(biVar, this.f7583a.p().h().longValue());
            return;
        }
        if (i != 2) {
            if (i == 3) {
                this.f7583a.u().a(biVar, this.f7583a.p().g().intValue());
                return;
            } else {
                if (i != 4) {
                    return;
                }
                this.f7583a.u().a(biVar, this.f7583a.p().d().booleanValue());
                return;
            }
        }
        kd kdVarU = this.f7583a.u();
        double dDoubleValue = this.f7583a.p().f().doubleValue();
        Bundle bundle = new Bundle();
        bundle.putDouble("r", dDoubleValue);
        try {
            biVar.a(bundle);
        } catch (RemoteException e) {
            kdVarU.s.y_().i().a("Error returning double value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void getUserProperties(String str, String str2, boolean z, com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        this.f7583a.z_().b(new ih(this, biVar, str, str2, z));
    }

    @Override // com.google.android.gms.f.j.bf
    public void initForTests(Map map) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.f.j.bf
    public void initialize(com.google.android.gms.e.b bVar, com.google.android.gms.f.j.bo boVar, long j) throws RemoteException {
        ey eyVar = this.f7583a;
        if (eyVar == null) {
            this.f7583a = ey.a((Context) com.google.android.gms.common.internal.q.a((Context) com.google.android.gms.e.d.a(bVar)), boVar, Long.valueOf(j));
        } else {
            eyVar.y_().i().a("Attempting to initialize multiple times");
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void isDataCollectionEnabled(com.google.android.gms.f.j.bi biVar) throws RemoteException {
        a();
        this.f7583a.z_().b(new kh(this, biVar));
    }

    @Override // com.google.android.gms.f.j.bf
    public void logEvent(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) throws RemoteException {
        a();
        this.f7583a.p().a(str, str2, bundle, z, z2, j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void logEventAndBundle(String str, String str2, Bundle bundle, com.google.android.gms.f.j.bi biVar, long j) throws RemoteException {
        a();
        com.google.android.gms.common.internal.q.a(str2);
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", "app");
        this.f7583a.z_().b(new hh(this, biVar, new u(str2, new s(bundle), "app", j), str));
    }

    @Override // com.google.android.gms.f.j.bf
    public void logHealthData(int i, String str, com.google.android.gms.e.b bVar, com.google.android.gms.e.b bVar2, com.google.android.gms.e.b bVar3) throws RemoteException {
        a();
        this.f7583a.y_().a(i, true, false, str, bVar == null ? null : com.google.android.gms.e.d.a(bVar), bVar2 == null ? null : com.google.android.gms.e.d.a(bVar2), bVar3 != null ? com.google.android.gms.e.d.a(bVar3) : null);
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityCreated(com.google.android.gms.e.b bVar, Bundle bundle, long j) throws RemoteException {
        a();
        hb hbVar = this.f7583a.p().f7931a;
        if (hbVar != null) {
            this.f7583a.p().t();
            hbVar.onActivityCreated((Activity) com.google.android.gms.e.d.a(bVar), bundle);
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityDestroyed(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        a();
        hb hbVar = this.f7583a.p().f7931a;
        if (hbVar != null) {
            this.f7583a.p().t();
            hbVar.onActivityDestroyed((Activity) com.google.android.gms.e.d.a(bVar));
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityPaused(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        a();
        hb hbVar = this.f7583a.p().f7931a;
        if (hbVar != null) {
            this.f7583a.p().t();
            hbVar.onActivityPaused((Activity) com.google.android.gms.e.d.a(bVar));
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityResumed(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        a();
        hb hbVar = this.f7583a.p().f7931a;
        if (hbVar != null) {
            this.f7583a.p().t();
            hbVar.onActivityResumed((Activity) com.google.android.gms.e.d.a(bVar));
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivitySaveInstanceState(com.google.android.gms.e.b bVar, com.google.android.gms.f.j.bi biVar, long j) throws RemoteException {
        a();
        hb hbVar = this.f7583a.p().f7931a;
        Bundle bundle = new Bundle();
        if (hbVar != null) {
            this.f7583a.p().t();
            hbVar.onActivitySaveInstanceState((Activity) com.google.android.gms.e.d.a(bVar), bundle);
        }
        try {
            biVar.a(bundle);
        } catch (RemoteException e) {
            this.f7583a.y_().i().a("Error returning bundle value to wrapper", e);
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityStarted(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        a();
        if (this.f7583a.p().f7931a != null) {
            this.f7583a.p().t();
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void onActivityStopped(com.google.android.gms.e.b bVar, long j) throws RemoteException {
        a();
        if (this.f7583a.p().f7931a != null) {
            this.f7583a.p().t();
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void performAction(Bundle bundle, com.google.android.gms.f.j.bi biVar, long j) throws RemoteException {
        a();
        biVar.a(null);
    }

    @Override // com.google.android.gms.f.j.bf
    public void registerOnMeasurementEventListener(com.google.android.gms.f.j.bl blVar) throws RemoteException {
        ga kjVar;
        a();
        synchronized (this.f7584b) {
            kjVar = this.f7584b.get(Integer.valueOf(blVar.b()));
            if (kjVar == null) {
                kjVar = new kj(this, blVar);
                this.f7584b.put(Integer.valueOf(blVar.b()), kjVar);
            }
        }
        this.f7583a.p().a(kjVar);
    }

    @Override // com.google.android.gms.f.j.bf
    public void resetAnalyticsData(long j) throws RemoteException {
        a();
        this.f7583a.p().a(j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void setConditionalUserProperty(Bundle bundle, long j) throws RemoteException {
        a();
        if (bundle == null) {
            this.f7583a.y_().K_().a("Conditional user property must not be null");
        } else {
            this.f7583a.p().a(bundle, j);
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void setConsent(Bundle bundle, long j) throws RemoteException {
        a();
        hc hcVarP = this.f7583a.p();
        nd.c();
        if (!hcVarP.s.f().e(null, da.au) || TextUtils.isEmpty(hcVarP.s.h().g())) {
            hcVarP.a(bundle, 0, j);
        } else {
            hcVarP.s.y_().j().a("Using developer consent only; google app id found");
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void setConsentThirdParty(Bundle bundle, long j) throws RemoteException {
        a();
        this.f7583a.p().a(bundle, -20, j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void setCurrentScreen(com.google.android.gms.e.b bVar, String str, String str2, long j) throws RemoteException {
        a();
        this.f7583a.r().a((Activity) com.google.android.gms.e.d.a(bVar), str, str2);
    }

    @Override // com.google.android.gms.f.j.bf
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
        a();
        hc hcVarP = this.f7583a.p();
        hcVarP.k();
        ey eyVar = hcVarP.s;
        hcVarP.s.z_().b(new ge(hcVarP, z));
    }

    @Override // com.google.android.gms.f.j.bf
    public void setDefaultEventParameters(Bundle bundle) {
        a();
        final hc hcVarP = this.f7583a.p();
        final Bundle bundle2 = bundle == null ? null : new Bundle(bundle);
        hcVarP.s.z_().b(new Runnable() { // from class: com.google.android.gms.measurement.internal.gd
            @Override // java.lang.Runnable
            public final void run() {
                hcVarP.a(bundle2);
            }
        });
    }

    @Override // com.google.android.gms.f.j.bf
    public void setEventInterceptor(com.google.android.gms.f.j.bl blVar) throws RemoteException {
        a();
        ki kiVar = new ki(this, blVar);
        if (this.f7583a.z_().d()) {
            this.f7583a.p().a(kiVar);
        } else {
            this.f7583a.z_().b(new ji(this, kiVar));
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void setInstanceIdProvider(com.google.android.gms.f.j.bn bnVar) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.f.j.bf
    public void setMeasurementEnabled(boolean z, long j) throws RemoteException {
        a();
        this.f7583a.p().a(Boolean.valueOf(z));
    }

    @Override // com.google.android.gms.f.j.bf
    public void setMinimumSessionDuration(long j) throws RemoteException {
        a();
    }

    @Override // com.google.android.gms.f.j.bf
    public void setSessionTimeoutDuration(long j) throws RemoteException {
        a();
        hc hcVarP = this.f7583a.p();
        ey eyVar = hcVarP.s;
        hcVarP.s.z_().b(new gg(hcVarP, j));
    }

    @Override // com.google.android.gms.f.j.bf
    public void setUserId(String str, long j) throws RemoteException {
        a();
        if (this.f7583a.f().e(null, da.as) && str != null && str.length() == 0) {
            this.f7583a.y_().i().a("User ID must be non-empty");
        } else {
            this.f7583a.p().a(null, "_id", str, true, j);
        }
    }

    @Override // com.google.android.gms.f.j.bf
    public void setUserProperty(String str, String str2, com.google.android.gms.e.b bVar, boolean z, long j) throws RemoteException {
        a();
        this.f7583a.p().a(str, str2, com.google.android.gms.e.d.a(bVar), z, j);
    }

    @Override // com.google.android.gms.f.j.bf
    public void unregisterOnMeasurementEventListener(com.google.android.gms.f.j.bl blVar) throws RemoteException {
        ga gaVarRemove;
        a();
        synchronized (this.f7584b) {
            gaVarRemove = this.f7584b.remove(Integer.valueOf(blVar.b()));
        }
        if (gaVarRemove == null) {
            gaVarRemove = new kj(this, blVar);
        }
        this.f7583a.p().b(gaVarRemove);
    }
}
