package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.f.j.ns;
import com.google.android.gms.f.j.ph;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class df extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f7682c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7683d;
    private String e;
    private long f;
    private final long g;
    private List<String> h;
    private int i;
    private String j;
    private String k;
    private String l;

    df(ey eyVar, long j) {
        super(eyVar);
        this.g = j;
    }

    final int E_() {
        k();
        return this.i;
    }

    final int F_() {
        k();
        return this.f7682c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v34, types: [com.google.android.gms.measurement.internal.fs, com.google.android.gms.measurement.internal.kd] */
    /* JADX WARN: Type inference failed for: r9v35, types: [com.google.android.gms.measurement.internal.fs] */
    /* JADX WARN: Type inference failed for: r9v39 */
    /* JADX WARN: Type inference failed for: r9v44 */
    /* JADX WARN: Type inference failed for: r9v45 */
    /* JADX WARN: Type inference failed for: r9v46 */
    final kk a(String str) {
        String str2;
        Class<?> clsLoadClass;
        Object objInvoke;
        String str3;
        long jMin;
        long j;
        u_();
        String strE = e();
        String strG = g();
        k();
        String str4 = this.f7681b;
        k();
        long j2 = this.f7682c;
        k();
        com.google.android.gms.common.internal.q.a(this.f7683d);
        String str5 = this.f7683d;
        this.s.f().p_();
        k();
        u_();
        long j3 = this.f;
        long j4 = j3;
        if (j3 == 0) {
            ?? U = this.s.u();
            Context contextO_ = this.s.O_();
            String packageName = this.s.O_().getPackageName();
            U.u_();
            com.google.android.gms.common.internal.q.a(contextO_);
            com.google.android.gms.common.internal.q.a(packageName);
            PackageManager packageManager = contextO_.getPackageManager();
            MessageDigest messageDigestE = kd.e("MD5");
            long j5 = -1;
            j5 = -1;
            if (messageDigestE == null) {
                U.s.y_().K_().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (U.a(contextO_, packageName)) {
                            j5 = 0;
                            U = U;
                        } else {
                            PackageInfo packageInfoB = com.google.android.gms.common.c.c.a(contextO_).b(U.s.O_().getPackageName(), 64);
                            if (packageInfoB.signatures == null || packageInfoB.signatures.length <= 0) {
                                U.s.y_().i().a("Could not get signatures");
                                U = U;
                            } else {
                                long jA = kd.a(messageDigestE.digest(packageInfoB.signatures[0].toByteArray()));
                                j5 = jA;
                                U = jA;
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        U.s.y_().K_().a("Package name not found", e);
                        j = 0;
                    }
                }
                j = 0;
                this.f = j;
                j4 = j;
            }
            j = j5;
            this.f = j;
            j4 = j;
        }
        long j6 = j4;
        boolean zD = this.s.D();
        boolean z = !this.s.m().k;
        u_();
        if (this.s.D()) {
            ph.c();
            if (this.s.f().e(null, da.af)) {
                this.s.y_().h().a("Disabled IID for tests.");
            } else {
                try {
                    clsLoadClass = this.s.O_().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                } catch (ClassNotFoundException unused) {
                }
                if (clsLoadClass != null) {
                    try {
                        objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.s.O_());
                    } catch (Exception unused2) {
                        this.s.y_().k().a("Failed to obtain Firebase Analytics instance");
                    }
                    if (objInvoke == null) {
                        str2 = null;
                    } else {
                        try {
                            str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", new Class[0]).invoke(objInvoke, new Object[0]);
                        } catch (Exception unused3) {
                            this.s.y_().j().a("Failed to retrieve Firebase Instance Id");
                            str2 = null;
                        }
                    }
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        ey eyVar = this.s;
        long jA2 = eyVar.m().f7745c.a();
        if (jA2 == 0) {
            str3 = strE;
            jMin = eyVar.f7790c;
        } else {
            str3 = strE;
            jMin = Math.min(eyVar.f7790c, jA2);
        }
        k();
        int i = this.i;
        boolean zG = this.s.f().g();
        ec ecVarM = this.s.m();
        ecVarM.u_();
        boolean z2 = ecVarM.b().getBoolean("deferred_analytics_collection", false);
        k();
        String str6 = this.k;
        Boolean boolValueOf = this.s.f().c("google_analytics_default_allow_ad_personalization_signals") == null ? null : Boolean.valueOf(!r2.booleanValue());
        long j7 = this.g;
        List<String> list = this.h;
        ns.c();
        return new kk(str3, strG, str4, j2, str5, 42097L, j6, str, zD, z, str2, 0L, jMin, i, zG, z2, str6, boolValueOf, j7, list, this.s.f().e(null, da.ad) ? f() : null, this.s.m().N_().c());
    }

    final String d() {
        k();
        return this.k;
    }

    final String e() {
        k();
        com.google.android.gms.common.internal.q.a(this.f7680a);
        return this.f7680a;
    }

    final String f() {
        k();
        com.google.android.gms.common.internal.q.a(this.l);
        return this.l;
    }

    final String g() {
        k();
        com.google.android.gms.common.internal.q.a(this.j);
        return this.j;
    }

    final List<String> h() {
        return this.h;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:0|2|(1:4)(23:106|6|(1:10)(2:11|(1:13))|102|14|(4:16|(1:18)(1:20)|104|21)|26|(1:31)(1:30)|32|SW:33|43|(1:45)|46|100|47|(1:49)(1:50)|51|52|(6:54|(1:56)(1:57)|58|(1:60)|61|(1:65))(2:66|(3:68|(1:70)(1:71)|72))|(3:74|(1:76)(1:77)|78)|82|(2:85|(1:87)(4:88|(3:91|(1:109)(1:110)|89)|108|94))(1:94)|(2:96|97)(2:98|99))|5|26|(2:28|31)(0)|32|SW:33|43|(0)|46|100|47|(0)(0)|51|52|(0)(0)|(0)|82|(0)(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0231, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0232, code lost:
    
        r13.s.y_().K_().a("Fetching Google App Id failed with exception. appId", com.google.android.gms.measurement.internal.dn.a(r0), r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a6 A[Catch: IllegalStateException -> 0x0231, TRY_ENTER, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e6 A[Catch: IllegalStateException -> 0x0231, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0212 A[Catch: IllegalStateException -> 0x0231, TryCatch #0 {IllegalStateException -> 0x0231, blocks: (B:47:0x0176, B:51:0x0191, B:54:0x01a6, B:58:0x01c4, B:61:0x01d1, B:63:0x01d9, B:74:0x0212, B:76:0x0228, B:78:0x022d, B:77:0x022b, B:65:0x01df, B:57:0x01c0, B:66:0x01e6, B:68:0x01ec, B:72:0x020a, B:71:0x0206), top: B:100:0x0176 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02a1  */
    @Override // com.google.android.gms.measurement.internal.ef
    @org.checkerframework.checker.nullness.qual.EnsuresNonNull({"appId", "appStore", "appName", "gmpAppId", "gaAppId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void i() {
        /*
            Method dump skipped, instruction units count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.df.i():void");
    }

    @Override // com.google.android.gms.measurement.internal.ef
    protected final boolean j() {
        return true;
    }
}
