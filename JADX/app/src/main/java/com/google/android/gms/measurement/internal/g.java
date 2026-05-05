package com.google.android.gms.measurement.internal;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class g extends fs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Boolean f7859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f f7860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f7861c;

    g(ey eyVar) {
        super(eyVar);
        this.f7860b = new f() { // from class: com.google.android.gms.measurement.internal.e
            @Override // com.google.android.gms.measurement.internal.f
            public final String a(String str, String str2) {
                return null;
            }
        };
    }

    private final String a(String str, String str2) {
        try {
            String str3 = (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, BuildConfig.FLAVOR);
            com.google.android.gms.common.internal.q.a(str3);
            return str3;
        } catch (ClassNotFoundException e) {
            this.s.y_().K_().a("Could not find SystemProperties class", e);
            return BuildConfig.FLAVOR;
        } catch (IllegalAccessException e2) {
            this.s.y_().K_().a("Could not access SystemProperties.get()", e2);
            return BuildConfig.FLAVOR;
        } catch (NoSuchMethodException e3) {
            this.s.y_().K_().a("Could not find SystemProperties.get() method", e3);
            return BuildConfig.FLAVOR;
        } catch (InvocationTargetException e4) {
            this.s.y_().K_().a("SystemProperties.get() threw an exception", e4);
            return BuildConfig.FLAVOR;
        }
    }

    public static final long l() {
        return da.f7678c.a(null).longValue();
    }

    public static final long m() {
        return da.C.a(null).longValue();
    }

    public final double a(String str, cz<Double> czVar) {
        if (str == null) {
            return czVar.a(null).doubleValue();
        }
        String strA = this.f7860b.a(str, czVar.a());
        if (TextUtils.isEmpty(strA)) {
            return czVar.a(null).doubleValue();
        }
        try {
            return czVar.a(Double.valueOf(Double.parseDouble(strA))).doubleValue();
        } catch (NumberFormatException unused) {
            return czVar.a(null).doubleValue();
        }
    }

    public final int a() {
        kd kdVarU = this.s.u();
        Boolean boolD = kdVarU.s.s().d();
        if (kdVarU.d() < 201500) {
            return (boolD == null || boolD.booleanValue()) ? 25 : 100;
        }
        return 100;
    }

    final int a(String str) {
        return a(str, da.G, 500, 2000);
    }

    public final int a(String str, cz<Integer> czVar, int i, int i2) {
        return Math.max(Math.min(b(str, czVar), i2), i);
    }

    final void a(f fVar) {
        this.f7860b = fVar;
    }

    public final int b(String str) {
        return a(str, da.H, 25, 100);
    }

    public final int b(String str, cz<Integer> czVar) {
        if (str == null) {
            return czVar.a(null).intValue();
        }
        String strA = this.f7860b.a(str, czVar.a());
        if (TextUtils.isEmpty(strA)) {
            return czVar.a(null).intValue();
        }
        try {
            return czVar.a(Integer.valueOf(Integer.parseInt(strA))).intValue();
        } catch (NumberFormatException unused) {
            return czVar.a(null).intValue();
        }
    }

    public final long c(String str, cz<Long> czVar) {
        if (str == null) {
            return czVar.a(null).longValue();
        }
        String strA = this.f7860b.a(str, czVar.a());
        if (TextUtils.isEmpty(strA)) {
            return czVar.a(null).longValue();
        }
        try {
            return czVar.a(Long.valueOf(Long.parseLong(strA))).longValue();
        } catch (NumberFormatException unused) {
            return czVar.a(null).longValue();
        }
    }

    final Boolean c(String str) {
        com.google.android.gms.common.internal.q.a(str);
        Bundle bundleQ_ = q_();
        if (bundleQ_ == null) {
            this.s.y_().K_().a("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        if (bundleQ_.containsKey(str)) {
            return Boolean.valueOf(bundleQ_.getBoolean(str));
        }
        return null;
    }

    public final String d() {
        return a("debug.firebase.analytics.app", BuildConfig.FLAVOR);
    }

    public final String d(String str, cz<String> czVar) {
        return str == null ? czVar.a(null) : czVar.a(this.f7860b.a(str, czVar.a()));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final java.util.List<java.lang.String> d(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r4 = "analytics.safelisted_events"
            com.google.android.gms.common.internal.q.a(r4)
            android.os.Bundle r0 = r3.q_()
            r1 = 0
            if (r0 != 0) goto L1d
            com.google.android.gms.measurement.internal.ey r4 = r3.s
            com.google.android.gms.measurement.internal.dn r4 = r4.y_()
            com.google.android.gms.measurement.internal.dl r4 = r4.K_()
            java.lang.String r0 = "Failed to load metadata: Metadata bundle is null"
            r4.a(r0)
        L1b:
            r4 = r1
            goto L2c
        L1d:
            boolean r2 = r0.containsKey(r4)
            if (r2 != 0) goto L24
            goto L1b
        L24:
            int r4 = r0.getInt(r4)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
        L2c:
            if (r4 == 0) goto L58
            com.google.android.gms.measurement.internal.ey r0 = r3.s     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.Context r0 = r0.O_()     // Catch: android.content.res.Resources.NotFoundException -> L48
            android.content.res.Resources r0 = r0.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L48
            int r4 = r4.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L48
            java.lang.String[] r4 = r0.getStringArray(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            if (r4 != 0) goto L43
            return r1
        L43:
            java.util.List r4 = java.util.Arrays.asList(r4)     // Catch: android.content.res.Resources.NotFoundException -> L48
            return r4
        L48:
            r4 = move-exception
            com.google.android.gms.measurement.internal.ey r0 = r3.s
            com.google.android.gms.measurement.internal.dn r0 = r0.y_()
            com.google.android.gms.measurement.internal.dl r0 = r0.K_()
            java.lang.String r2 = "Failed to load string array from metadata: resource not found"
            r0.a(r2, r4)
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.g.d(java.lang.String):java.util.List");
    }

    public final boolean e(String str) {
        return "1".equals(this.f7860b.a(str, "gaia_collection_enabled"));
    }

    public final boolean e(String str, cz<Boolean> czVar) {
        if (str == null) {
            return czVar.a(null).booleanValue();
        }
        String strA = this.f7860b.a(str, czVar.a());
        return TextUtils.isEmpty(strA) ? czVar.a(null).booleanValue() : czVar.a(Boolean.valueOf(Boolean.parseBoolean(strA))).booleanValue();
    }

    final String f() {
        this.s.D_();
        return "FA";
    }

    public final boolean f(String str) {
        return "1".equals(this.f7860b.a(str, "measurement.event_sampling_enabled"));
    }

    public final boolean g() {
        Boolean boolC = c("google_analytics_adid_collection_enabled");
        return boolC == null || boolC.booleanValue();
    }

    public final boolean h() {
        Boolean boolC = c("google_analytics_automatic_screen_reporting_enabled");
        return boolC == null || boolC.booleanValue();
    }

    public final boolean i() {
        this.s.D_();
        Boolean boolC = c("firebase_analytics_collection_deactivated");
        return boolC != null && boolC.booleanValue();
    }

    final boolean j() {
        if (this.f7859a == null) {
            Boolean boolC = c("app_measurement_lite");
            this.f7859a = boolC;
            if (boolC == null) {
                this.f7859a = false;
            }
        }
        return this.f7859a.booleanValue() || !this.s.H();
    }

    public final long p_() {
        this.s.D_();
        return 42097L;
    }

    final Bundle q_() {
        try {
            if (this.s.O_().getPackageManager() == null) {
                this.s.y_().K_().a("Failed to load metadata: PackageManager is null");
                return null;
            }
            ApplicationInfo applicationInfoA = com.google.android.gms.common.c.c.a(this.s.O_()).a(this.s.O_().getPackageName(), 128);
            if (applicationInfoA != null) {
                return applicationInfoA.metaData;
            }
            this.s.y_().K_().a("Failed to load metadata: ApplicationInfo is null");
            return null;
        } catch (PackageManager.NameNotFoundException e) {
            this.s.y_().K_().a("Failed to load metadata: Package name not found", e);
            return null;
        }
    }

    public final String r_() {
        return a("debug.deferred.deeplink", BuildConfig.FLAVOR);
    }

    @EnsuresNonNull({"this.isMainProcess"})
    public final boolean s_() {
        if (this.f7861c == null) {
            synchronized (this) {
                if (this.f7861c == null) {
                    ApplicationInfo applicationInfo = this.s.O_().getApplicationInfo();
                    String strA = com.google.android.gms.common.util.n.a();
                    if (applicationInfo != null) {
                        String str = applicationInfo.processName;
                        boolean z = false;
                        if (str != null && str.equals(strA)) {
                            z = true;
                        }
                        this.f7861c = Boolean.valueOf(z);
                    }
                    if (this.f7861c == null) {
                        this.f7861c = Boolean.TRUE;
                        this.s.y_().K_().a("My process not in the list of running processes");
                    }
                }
            }
        }
        return this.f7861c.booleanValue();
    }
}
