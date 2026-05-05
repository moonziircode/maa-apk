package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.f.j.mz;
import com.google.android.gms.f.j.nd;
import java.net.URL;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.checkerframework.dataflow.qual.Pure;
import org.checkerframework.dataflow.qual.SideEffectFree;

/* JADX INFO: loaded from: classes.dex */
public final class ey implements fu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile ey f7787d;
    private df A;
    private Boolean C;
    private long D;
    private volatile Boolean E;
    private volatile boolean F;
    private int G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Boolean f7788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Boolean f7789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f7790c;
    private final Context e;
    private final String f;
    private final String g;
    private final String h;
    private final boolean i;
    private final b j;
    private final g k;
    private final ec l;
    private final dn m;
    private final ev n;
    private final jg o;
    private final kd p;
    private final di q;
    private final com.google.android.gms.common.util.f r;
    private final hr s;
    private final hc t;
    private final cd u;
    private final hg v;
    private final String w;
    private dh x;
    private ir y;
    private o z;
    private boolean B = false;
    private final AtomicInteger H = new AtomicInteger(0);

    ey(gb gbVar) {
        Bundle bundle;
        com.google.android.gms.common.internal.q.a(gbVar);
        b bVar = new b(gbVar.f7862a);
        this.j = bVar;
        cx.f7671a = bVar;
        Context context = gbVar.f7862a;
        this.e = context;
        this.f = gbVar.f7863b;
        this.g = gbVar.f7864c;
        this.h = gbVar.f7865d;
        this.i = gbVar.h;
        this.E = gbVar.e;
        this.w = gbVar.j;
        this.F = true;
        com.google.android.gms.f.j.bo boVar = gbVar.g;
        if (boVar != null && (bundle = boVar.g) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f7788a = (Boolean) obj;
            }
            Object obj2 = boVar.g.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f7789b = (Boolean) obj2;
            }
        }
        com.google.android.gms.f.j.gp.a(context);
        com.google.android.gms.common.util.f fVarD = com.google.android.gms.common.util.i.d();
        this.r = fVarD;
        Long l = gbVar.i;
        this.f7790c = l != null ? l.longValue() : fVarD.a();
        this.k = new g(this);
        ec ecVar = new ec(this);
        ecVar.o();
        this.l = ecVar;
        dn dnVar = new dn(this);
        dnVar.o();
        this.m = dnVar;
        kd kdVar = new kd(this);
        kdVar.o();
        this.p = kdVar;
        di diVar = new di(this);
        diVar.o();
        this.q = diVar;
        this.u = new cd(this);
        hr hrVar = new hr(this);
        hrVar.l();
        this.s = hrVar;
        hc hcVar = new hc(this);
        hcVar.l();
        this.t = hcVar;
        jg jgVar = new jg(this);
        jgVar.l();
        this.o = jgVar;
        hg hgVar = new hg(this);
        hgVar.o();
        this.v = hgVar;
        ev evVar = new ev(this);
        evVar.o();
        this.n = evVar;
        com.google.android.gms.f.j.bo boVar2 = gbVar.g;
        boolean z = boVar2 == null || boVar2.f5843b == 0;
        if (context.getApplicationContext() instanceof Application) {
            hc hcVarP = p();
            if (hcVarP.s.e.getApplicationContext() instanceof Application) {
                Application application = (Application) hcVarP.s.e.getApplicationContext();
                if (hcVarP.f7931a == null) {
                    hcVarP.f7931a = new hb(hcVarP, null);
                }
                if (z) {
                    application.unregisterActivityLifecycleCallbacks(hcVarP.f7931a);
                    application.registerActivityLifecycleCallbacks(hcVarP.f7931a);
                    hcVarP.s.y_().h().a("Registered activity lifecycle callback");
                }
            }
        } else {
            y_().i().a("Application context is not an Application");
        }
        evVar.b(new ex(this, gbVar));
    }

    static final void I() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    public static ey a(Context context, com.google.android.gms.f.j.bo boVar, Long l) {
        Bundle bundle;
        if (boVar != null && (boVar.e == null || boVar.f == null)) {
            boVar = new com.google.android.gms.f.j.bo(boVar.f5842a, boVar.f5843b, boVar.f5844c, boVar.f5845d, null, null, boVar.g, null);
        }
        com.google.android.gms.common.internal.q.a(context);
        com.google.android.gms.common.internal.q.a(context.getApplicationContext());
        if (f7787d == null) {
            synchronized (ey.class) {
                if (f7787d == null) {
                    f7787d = new ey(new gb(context, boVar, l));
                }
            }
        } else if (boVar != null && (bundle = boVar.g) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            com.google.android.gms.common.internal.q.a(f7787d);
            f7787d.E = Boolean.valueOf(boVar.g.getBoolean("dataCollectionDefaultEnabled"));
        }
        com.google.android.gms.common.internal.q.a(f7787d);
        return f7787d;
    }

    private static final void a(ef efVar) {
        if (efVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (efVar.n()) {
            return;
        }
        String strValueOf = String.valueOf(efVar.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    static /* synthetic */ void a(ey eyVar, gb gbVar) {
        eyVar.z_().u_();
        eyVar.k.f();
        o oVar = new o(eyVar);
        oVar.o();
        eyVar.z = oVar;
        df dfVar = new df(eyVar, gbVar.f);
        dfVar.l();
        eyVar.A = dfVar;
        dh dhVar = new dh(eyVar);
        dhVar.l();
        eyVar.x = dhVar;
        ir irVar = new ir(eyVar);
        irVar.l();
        eyVar.y = irVar;
        eyVar.p.p();
        eyVar.l.p();
        eyVar.A.m();
        dl dlVarG = eyVar.y_().g();
        eyVar.k.p_();
        dlVarG.a("App measurement initialized, version", 42097L);
        eyVar.y_().g().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strE = dfVar.e();
        if (TextUtils.isEmpty(eyVar.f)) {
            if (eyVar.u().g(strE)) {
                eyVar.y_().g().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                dl dlVarG2 = eyVar.y_().g();
                String strValueOf = String.valueOf(strE);
                dlVarG2.a(strValueOf.length() != 0 ? "To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(strValueOf) : new String("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app "));
            }
        }
        eyVar.y_().J_().a("Debug-level message logging enabled");
        if (eyVar.G != eyVar.H.get()) {
            eyVar.y_().K_().a("Not all components initialized", Integer.valueOf(eyVar.G), Integer.valueOf(eyVar.H.get()));
        }
        eyVar.B = true;
    }

    private static final void a(fs fsVar) {
        if (fsVar == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void a(ft ftVar) {
        if (ftVar == null) {
            throw new IllegalStateException("Component not created");
        }
        if (ftVar.q()) {
            return;
        }
        String strValueOf = String.valueOf(ftVar.getClass());
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 27);
        sb.append("Component not initialized: ");
        sb.append(strValueOf);
        throw new IllegalStateException(sb.toString());
    }

    final void A() {
        this.G++;
    }

    public final void B() {
        z_().u_();
        a((ft) q());
        String strE = h().e();
        Pair<String, Boolean> pairA = m().a(strE);
        if (!this.k.g() || ((Boolean) pairA.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairA.first)) {
            y_().J_().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        hg hgVarQ = q();
        hgVarQ.m();
        ConnectivityManager connectivityManager = (ConnectivityManager) hgVarQ.s.e.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            y_().i().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        kd kdVarU = u();
        h().s.k.p_();
        URL urlA = kdVarU.a(42097L, strE, (String) pairA.first, m().n.a() - 1);
        if (urlA != null) {
            hg hgVarQ2 = q();
            ew ewVar = new ew(this);
            hgVarQ2.u_();
            hgVarQ2.m();
            com.google.android.gms.common.internal.q.a(urlA);
            com.google.android.gms.common.internal.q.a(ewVar);
            hgVarQ2.s.z_().a(new hf(hgVarQ2, strE, urlA, null, null, ewVar, null));
        }
    }

    public final boolean C() {
        return this.E != null && this.E.booleanValue();
    }

    public final boolean D() {
        return a() == 0;
    }

    @Override // com.google.android.gms.measurement.internal.fu
    @Pure
    public final b D_() {
        return this.j;
    }

    public final boolean E() {
        z_().u_();
        return this.F;
    }

    @Pure
    public final boolean F() {
        return TextUtils.isEmpty(this.f);
    }

    protected final boolean G() {
        if (!this.B) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        z_().u_();
        Boolean bool = this.C;
        if (bool == null || this.D == 0 || (!bool.booleanValue() && Math.abs(this.r.b() - this.D) > 1000)) {
            this.D = this.r.b();
            boolean z = true;
            Boolean boolValueOf = Boolean.valueOf(u().f("android.permission.INTERNET") && u().f("android.permission.ACCESS_NETWORK_STATE") && (com.google.android.gms.common.c.c.a(this.e).a() || this.k.j() || (kd.a(this.e) && kd.a(this.e, false))));
            this.C = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!u().a(h().g(), h().d(), h().f()) && TextUtils.isEmpty(h().d())) {
                    z = false;
                }
                this.C = Boolean.valueOf(z);
            }
        }
        return this.C.booleanValue();
    }

    @Pure
    public final boolean H() {
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.fu
    @Pure
    public final Context O_() {
        return this.e;
    }

    public final int a() {
        z_().u_();
        if (this.k.i()) {
            return 1;
        }
        Boolean bool = this.f7789b;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        z_().u_();
        if (!this.F) {
            return 8;
        }
        Boolean boolD = m().d();
        if (boolD != null) {
            return boolD.booleanValue() ? 0 : 3;
        }
        g gVar = this.k;
        b bVar = gVar.s.j;
        Boolean boolC = gVar.c("firebase_analytics_collection_enabled");
        if (boolC != null) {
            return boolC.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f7788a;
        return bool2 != null ? bool2.booleanValue() ? 0 : 5 : (!this.k.e(null, da.S) || this.E == null || this.E.booleanValue()) ? 0 : 7;
    }

    protected final void a(com.google.android.gms.f.j.bo boVar) {
        h hVar;
        z_().u_();
        h hVarN_ = m().N_();
        ec ecVarM = m();
        ey eyVar = ecVarM.s;
        ecVarM.u_();
        int i = 100;
        int i2 = ecVarM.b().getInt("consent_source", 100);
        g gVar = this.k;
        ey eyVar2 = gVar.s;
        Boolean boolC = gVar.c("google_analytics_default_allow_ad_storage");
        g gVar2 = this.k;
        ey eyVar3 = gVar2.s;
        Boolean boolC2 = gVar2.c("google_analytics_default_allow_analytics_storage");
        if (!(boolC == null && boolC2 == null) && m().a(-10)) {
            hVar = new h(boolC, boolC2);
            i = -10;
        } else {
            if (TextUtils.isEmpty(h().g()) || !(i2 == 0 || i2 == 30 || i2 == 10 || i2 == 30 || i2 == 30 || i2 == 40)) {
                nd.c();
                if ((!this.k.e(null, da.au) || TextUtils.isEmpty(h().g())) && boVar != null && boVar.g != null && m().a(30)) {
                    hVar = h.a(boVar.g);
                    if (!hVar.equals(h.f7927a)) {
                        i = 30;
                    }
                }
            } else {
                p().a(h.f7927a, -10, this.f7790c);
            }
            hVar = null;
        }
        if (hVar != null) {
            p().a(hVar, i, this.f7790c);
            hVarN_ = hVar;
        }
        p().a(hVarN_);
        if (m().f7745c.a() == 0) {
            y_().h().a("Persisting first open", Long.valueOf(this.f7790c));
            m().f7745c.a(this.f7790c);
        }
        p().f7932b.b();
        if (G()) {
            if (!TextUtils.isEmpty(h().g()) || !TextUtils.isEmpty(h().d())) {
                kd kdVarU = u();
                String strG = h().g();
                ec ecVarM2 = m();
                ecVarM2.u_();
                String string = ecVarM2.b().getString("gmp_app_id", null);
                String strD = h().d();
                ec ecVarM3 = m();
                ecVarM3.u_();
                if (kdVarU.a(strG, string, strD, ecVarM3.b().getString("admob_app_id", null))) {
                    y_().g().a("Rechecking which service to use due to a GMP App Id change");
                    ec ecVarM4 = m();
                    ecVarM4.u_();
                    Boolean boolD = ecVarM4.d();
                    SharedPreferences.Editor editorEdit = ecVarM4.b().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolD != null) {
                        ecVarM4.a(boolD);
                    }
                    i().H_();
                    this.y.h();
                    this.y.g();
                    m().f7745c.a(this.f7790c);
                    m().e.a(null);
                }
                ec ecVarM5 = m();
                String strG2 = h().g();
                ecVarM5.u_();
                SharedPreferences.Editor editorEdit2 = ecVarM5.b().edit();
                editorEdit2.putString("gmp_app_id", strG2);
                editorEdit2.apply();
                ec ecVarM6 = m();
                String strD2 = h().d();
                ecVarM6.u_();
                SharedPreferences.Editor editorEdit3 = ecVarM6.b().edit();
                editorEdit3.putString("admob_app_id", strD2);
                editorEdit3.apply();
            }
            if (!m().N_().e()) {
                m().e.a(null);
            }
            p().b(m().e.a());
            mz.c();
            if (this.k.e(null, da.ai)) {
                try {
                    u().s.e.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(m().o.a())) {
                        y_().i().a("Remote config removed with active feature rollouts");
                        m().o.a(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(h().g()) || !TextUtils.isEmpty(h().d())) {
                boolean zD = D();
                if (!m().g() && !this.k.i()) {
                    m().a(!zD);
                }
                if (zD) {
                    p().s();
                }
                t().f8078a.a();
                s().a(new AtomicReference<>());
                s().a(m().r.a());
            }
        } else if (D()) {
            if (!u().f("android.permission.INTERNET")) {
                y_().K_().a("App is missing INTERNET permission");
            }
            if (!u().f("android.permission.ACCESS_NETWORK_STATE")) {
                y_().K_().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!com.google.android.gms.common.c.c.a(this.e).a() && !this.k.j()) {
                if (!kd.a(this.e)) {
                    y_().K_().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!kd.a(this.e, false)) {
                    y_().K_().a("AppMeasurementService not registered/enabled");
                }
            }
            y_().K_().a("Uploading is not possible. App measurement disabled");
        }
        m().i.a(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ void a(java.lang.String r7, int r8, java.lang.Throwable r9, byte[] r10, java.util.Map r11) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ey.a(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void a(boolean z) {
        this.E = Boolean.valueOf(z);
    }

    public final void b(boolean z) {
        z_().u_();
        this.F = z;
    }

    @Override // com.google.android.gms.measurement.internal.fu
    @Pure
    public final com.google.android.gms.common.util.f c() {
        return this.r;
    }

    @Pure
    public final cd d() {
        cd cdVar = this.u;
        if (cdVar != null) {
            return cdVar;
        }
        throw new IllegalStateException("Component not created");
    }

    @Pure
    public final g f() {
        return this.k;
    }

    @Pure
    public final o g() {
        a((ft) this.z);
        return this.z;
    }

    @Pure
    public final df h() {
        a((ef) this.A);
        return this.A;
    }

    @Pure
    public final dh i() {
        a((ef) this.x);
        return this.x;
    }

    @Pure
    public final di j() {
        a((fs) this.q);
        return this.q;
    }

    public final dn l() {
        dn dnVar = this.m;
        if (dnVar == null || !dnVar.q()) {
            return null;
        }
        return this.m;
    }

    @Pure
    public final ec m() {
        a((fs) this.l);
        return this.l;
    }

    @SideEffectFree
    final ev o() {
        return this.n;
    }

    @Pure
    public final hc p() {
        a((ef) this.t);
        return this.t;
    }

    @Pure
    public final hg q() {
        a((ft) this.v);
        return this.v;
    }

    @Pure
    public final hr r() {
        a((ef) this.s);
        return this.s;
    }

    @Pure
    public final ir s() {
        a((ef) this.y);
        return this.y;
    }

    @Pure
    public final jg t() {
        a((ef) this.o);
        return this.o;
    }

    @Pure
    public final kd u() {
        a((fs) this.p);
        return this.p;
    }

    @Pure
    public final String v() {
        return this.f;
    }

    @Pure
    public final String w() {
        return this.g;
    }

    @Pure
    public final String x() {
        return this.h;
    }

    @Pure
    public final String y() {
        return this.w;
    }

    @Override // com.google.android.gms.measurement.internal.fu
    @Pure
    public final dn y_() {
        a((ft) this.m);
        return this.m;
    }

    final void z() {
        this.H.incrementAndGet();
    }

    @Override // com.google.android.gms.measurement.internal.fu
    @Pure
    public final ev z_() {
        a((ft) this.n);
        return this.n;
    }
}
