package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.f.j.ma;
import com.google.android.gms.f.j.oi;
import com.google.android.gms.f.j.oo;
import com.google.android.gms.f.j.pt;
import com.google.android.gms.f.j.pv;
import com.google.android.gms.f.j.pw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class ep extends jm implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.b.e<String, com.google.android.gms.f.j.bc> f7766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final pt f7767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Map<String, String>> f7768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Map<String, Boolean>> f7769d;
    private final Map<String, Map<String, Boolean>> e;
    private final Map<String, com.google.android.gms.f.j.dv> g;
    private final Map<String, Map<String, Integer>> h;
    private final Map<String, String> i;

    ep(jw jwVar) {
        super(jwVar);
        this.f7768c = new androidx.b.a();
        this.f7769d = new androidx.b.a();
        this.e = new androidx.b.a();
        this.g = new androidx.b.a();
        this.i = new androidx.b.a();
        this.h = new androidx.b.a();
        this.f7766a = new em(this, 20);
        this.f7767b = new en(this);
    }

    static /* synthetic */ com.google.android.gms.f.j.bc a(ep epVar, String str) throws Throwable {
        epVar.v();
        com.google.android.gms.common.internal.q.a(str);
        oo.c();
        if (!epVar.s.f().e(null, da.av) || !epVar.f(str)) {
            return null;
        }
        if (!epVar.g.containsKey(str) || epVar.g.get(str) == null) {
            epVar.i(str);
        } else {
            epVar.a(str, epVar.g.get(str));
        }
        return epVar.f7766a.a().get(str);
    }

    private final com.google.android.gms.f.j.dv a(String str, byte[] bArr) {
        if (bArr == null) {
            return com.google.android.gms.f.j.dv.f();
        }
        try {
            com.google.android.gms.f.j.dv dvVarV = ((com.google.android.gms.f.j.du) jy.a(com.google.android.gms.f.j.dv.d(), bArr)).v();
            this.s.y_().h().a("Parsed config. version, gmp_app_id", dvVarV.m() ? Long.valueOf(dvVarV.c()) : null, dvVarV.l() ? dvVarV.g() : null);
            return dvVarV;
        } catch (com.google.android.gms.f.j.jh e) {
            this.s.y_().i().a("Unable to merge remote config. appId", dn.a(str), e);
            return com.google.android.gms.f.j.dv.f();
        } catch (RuntimeException e2) {
            this.s.y_().i().a("Unable to merge remote config. appId", dn.a(str), e2);
            return com.google.android.gms.f.j.dv.f();
        }
    }

    private static final Map<String, String> a(com.google.android.gms.f.j.dv dvVar) {
        androidx.b.a aVar = new androidx.b.a();
        if (dvVar != null) {
            for (com.google.android.gms.f.j.dx dxVar : dvVar.j()) {
                aVar.put(dxVar.b(), dxVar.c());
            }
        }
        return aVar;
    }

    private final void a(String str, com.google.android.gms.f.j.du duVar) {
        androidx.b.a aVar = new androidx.b.a();
        androidx.b.a aVar2 = new androidx.b.a();
        androidx.b.a aVar3 = new androidx.b.a();
        if (duVar != null) {
            for (int i = 0; i < duVar.a(); i++) {
                com.google.android.gms.f.j.dr drVarAn = duVar.a(i).an();
                if (TextUtils.isEmpty(drVarAn.b())) {
                    this.s.y_().i().a("EventConfig contained null event name");
                } else {
                    String strB = drVarAn.b();
                    String strB2 = fw.b(drVarAn.b());
                    if (!TextUtils.isEmpty(strB2)) {
                        drVarAn.a(strB2);
                        duVar.a(i, drVarAn);
                    }
                    aVar.put(strB, Boolean.valueOf(drVarAn.c()));
                    aVar2.put(drVarAn.b(), Boolean.valueOf(drVarAn.d()));
                    if (drVarAn.e()) {
                        if (drVarAn.a() < 2 || drVarAn.a() > 65535) {
                            this.s.y_().i().a("Invalid sampling rate. Event name, sample rate", drVarAn.b(), Integer.valueOf(drVarAn.a()));
                        } else {
                            aVar3.put(drVarAn.b(), Integer.valueOf(drVarAn.a()));
                        }
                    }
                }
            }
        }
        this.f7769d.put(str, aVar);
        this.e.put(str, aVar2);
        this.h.put(str, aVar3);
    }

    private final void a(final String str, com.google.android.gms.f.j.dv dvVar) {
        if (dvVar.a() == 0) {
            this.f7766a.b(str);
            return;
        }
        this.s.y_().h().a("EES programs found", Integer.valueOf(dvVar.a()));
        com.google.android.gms.f.j.fi fiVar = dvVar.i().get(0);
        try {
            com.google.android.gms.f.j.bc bcVar = new com.google.android.gms.f.j.bc();
            bcVar.a("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.ej
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new ma("internal.remoteConfig", new eo(this.f7756a, str));
                }
            });
            bcVar.a("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.el
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final ep epVar = this.f7760a;
                    final String str2 = str;
                    return new pw("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.ek
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ep epVar2 = epVar;
                            String str3 = str2;
                            fg fgVarC = epVar2.f.g().c(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            epVar2.s.f().p_();
                            map.put("gmp_version", 42097L);
                            if (fgVarC != null) {
                                String strW = fgVarC.w();
                                if (strW != null) {
                                    map.put("app_version", strW);
                                }
                                map.put("app_version_int", Long.valueOf(fgVarC.b()));
                                map.put("dynamite_version", Long.valueOf(fgVarC.k()));
                            }
                            return map;
                        }
                    });
                }
            });
            bcVar.a("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.ei
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new pv(this.f7755a.f7767b);
                }
            });
            bcVar.a(fiVar);
            this.f7766a.a(str, bcVar);
            this.s.y_().h().a("EES program loaded for appId, activities", str, Integer.valueOf(fiVar.a().a()));
            Iterator<com.google.android.gms.f.j.fg> it = fiVar.a().d().iterator();
            while (it.hasNext()) {
                this.s.y_().h().a("EES program activity", it.next().b());
            }
        } catch (com.google.android.gms.f.j.bx unused) {
            this.s.y_().K_().a("Failed to load EES program. appId", str);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0121: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:42:0x0121 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void i(java.lang.String r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 297
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.ep.i(java.lang.String):void");
    }

    protected final com.google.android.gms.f.j.dv a(String str) {
        v();
        u_();
        com.google.android.gms.common.internal.q.a(str);
        i(str);
        return this.g.get(str);
    }

    @Override // com.google.android.gms.measurement.internal.f
    public final String a(String str, String str2) throws Throwable {
        u_();
        i(str);
        Map<String, String> map = this.f7768c.get(str);
        if (map != null) {
            return map.get(str2);
        }
        return null;
    }

    protected final boolean a(String str, byte[] bArr, String str2) throws Throwable {
        v();
        u_();
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.f.j.du duVarAn = a(str, bArr).an();
        if (duVarAn == null) {
            return false;
        }
        a(str, duVarAn);
        oo.c();
        if (this.s.f().e(null, da.av)) {
            a(str, duVarAn.v());
        }
        this.g.put(str, duVarAn.v());
        this.i.put(str, str2);
        this.f7768c.put(str, a(duVarAn.v()));
        this.f.g().a(str, new ArrayList(duVarAn.c()));
        try {
            duVarAn.b();
            bArr = duVarAn.v().ak();
        } catch (RuntimeException e) {
            this.s.y_().i().a("Unable to serialize reduced-size config. Storing full config instead. appId", dn.a(str), e);
        }
        oi.c();
        if (this.s.f().e(null, da.at)) {
            this.f.g().a(str, bArr, str2);
        } else {
            this.f.g().a(str, bArr, (String) null);
        }
        this.g.put(str, duVarAn.v());
        return true;
    }

    final int b(String str, String str2) throws Throwable {
        Integer num;
        u_();
        i(str);
        Map<String, Integer> map = this.h.get(str);
        if (map == null || (num = map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final String b(String str) {
        u_();
        return this.i.get(str);
    }

    protected final void c(String str) {
        u_();
        this.i.put(str, null);
    }

    final boolean c(String str, String str2) throws Throwable {
        Boolean bool;
        u_();
        i(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.e.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final void d(String str) {
        u_();
        this.g.remove(str);
    }

    final boolean d(String str, String str2) throws Throwable {
        Boolean bool;
        u_();
        i(str);
        if (g(str) && kd.h(str2)) {
            return true;
        }
        if (h(str) && kd.i(str2)) {
            return true;
        }
        Map<String, Boolean> map = this.f7769d.get(str);
        if (map == null || (bool = map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean e(String str) {
        u_();
        com.google.android.gms.f.j.dv dvVarA = a(str);
        if (dvVarA == null) {
            return false;
        }
        return dvVarA.k();
    }

    public final boolean f(String str) {
        com.google.android.gms.f.j.dv dvVar;
        oo.c();
        return (!this.s.f().e(null, da.av) || TextUtils.isEmpty(str) || (dvVar = this.g.get(str)) == null || dvVar.a() == 0) ? false : true;
    }

    final boolean g(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_internal"));
    }

    final boolean h(String str) {
        return "1".equals(a(str, "measurement.upload.blacklist_public"));
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        return false;
    }
}
