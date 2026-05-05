package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class hr extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected hk f7967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile hk f7968b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile hk f7969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Activity, hk> f7970d;
    private Activity e;
    private volatile boolean f;
    private volatile hk g;
    private hk h;
    private boolean i;
    private final Object j;
    private hk k;
    private String l;

    public hr(ey eyVar) {
        super(eyVar);
        this.j = new Object();
        this.f7970d = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(hk hkVar, hk hkVar2, long j, boolean z, Bundle bundle) {
        long j2;
        long j3;
        u_();
        boolean z2 = false;
        boolean z3 = (hkVar2 != null && hkVar2.f7950c == hkVar.f7950c && kd.c(hkVar2.f7949b, hkVar.f7949b) && kd.c(hkVar2.f7948a, hkVar.f7948a)) ? false : true;
        if (z && this.f7967a != null) {
            z2 = true;
        }
        if (z3) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            kd.a(hkVar, bundle2, true);
            if (hkVar2 != null) {
                String str = hkVar2.f7948a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = hkVar2.f7949b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", hkVar2.f7950c);
            }
            if (z2) {
                je jeVar = this.s.t().f8079b;
                long j4 = j - jeVar.f8074b;
                jeVar.f8074b = j;
                if (j4 > 0) {
                    this.s.u().a(bundle2, j4);
                }
            }
            if (!this.s.f().h()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != hkVar.e ? "auto" : "app";
            long jA = this.s.c().a();
            if (hkVar.e) {
                j2 = jA;
                long j5 = hkVar.f;
                if (j5 != 0) {
                    j3 = j5;
                }
                this.s.p().a(str3, "_vs", j3, bundle2);
            } else {
                j2 = jA;
            }
            j3 = j2;
            this.s.p().a(str3, "_vs", j3, bundle2);
        }
        if (z2) {
            a(this.f7967a, true, j);
        }
        this.f7967a = hkVar;
        if (hkVar.e) {
            this.h = hkVar;
        }
        this.s.s().a(hkVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(hk hkVar, boolean z, long j) {
        this.s.d().a(this.s.c().b());
        if (!this.s.t().f8079b.a(hkVar != null && hkVar.f7951d, z, j) || hkVar == null) {
            return;
        }
        hkVar.f7951d = false;
    }

    static /* synthetic */ void a(hr hrVar, Bundle bundle, hk hkVar, hk hkVar2, long j) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        hrVar.a(hkVar, hkVar2, j, true, hrVar.s.u().a((String) null, "screen_view", bundle, (List<String>) null, false));
    }

    private final hk d(Activity activity) {
        com.google.android.gms.common.internal.q.a(activity);
        hk hkVar = this.f7970d.get(activity);
        if (hkVar == null) {
            hk hkVar2 = new hk(null, a(activity.getClass(), "Activity"), this.s.u().g());
            this.f7970d.put(activity, hkVar2);
            hkVar = hkVar2;
        }
        return this.g != null ? this.g : hkVar;
    }

    public final hk a(boolean z) {
        k();
        u_();
        if (!z) {
            return this.f7967a;
        }
        hk hkVar = this.f7967a;
        return hkVar != null ? hkVar : this.h;
    }

    final String a(Class<?> cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : BuildConfig.FLAVOR;
        int length2 = str2.length();
        this.s.f();
        if (length2 <= 100) {
            return str2;
        }
        this.s.f();
        return str2.substring(0, 100);
    }

    public final void a(Activity activity) {
        synchronized (this.j) {
            if (activity == this.e) {
                this.e = null;
            }
        }
        if (this.s.f().h()) {
            this.f7970d.remove(activity);
        }
    }

    public final void a(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.s.f().h() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f7970d.put(activity, new hk(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r1 <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r1 <= 100) goto L39;
     */
    @java.lang.Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.hr.a(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (r2 > 100) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        if (r4 > 100) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.hr.a(android.os.Bundle, long):void");
    }

    public final void a(String str, hk hkVar) {
        u_();
        synchronized (this) {
            String str2 = this.l;
            if (str2 == null || str2.equals(str) || hkVar != null) {
                this.l = str;
                this.k = hkVar;
            }
        }
    }

    public final void b(Activity activity) {
        synchronized (this.j) {
            this.i = false;
            this.f = true;
        }
        long jB = this.s.c().b();
        if (!this.s.f().h()) {
            this.f7968b = null;
            this.s.z_().b(new ho(this, jB));
        } else {
            hk hkVarD = d(activity);
            this.f7969c = this.f7968b;
            this.f7968b = null;
            this.s.z_().b(new hp(this, hkVarD, jB));
        }
    }

    public final void b(Activity activity, Bundle bundle) {
        hk hkVar;
        if (!this.s.f().h() || bundle == null || (hkVar = this.f7970d.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", hkVar.f7950c);
        bundle2.putString("name", hkVar.f7948a);
        bundle2.putString("referrer_name", hkVar.f7949b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    public final void c(Activity activity) {
        synchronized (this.j) {
            this.i = true;
            if (activity != this.e) {
                synchronized (this.j) {
                    this.e = activity;
                    this.f = false;
                }
                if (this.s.f().h()) {
                    this.g = null;
                    this.s.z_().b(new hq(this));
                }
            }
        }
        if (!this.s.f().h()) {
            this.f7968b = this.g;
            this.s.z_().b(new hn(this));
        } else {
            a(activity, d(activity), false);
            cd cdVarD = this.s.d();
            cdVarD.s.z_().b(new bc(cdVarD, cdVarD.s.c().b()));
        }
    }

    public final hk d() {
        return this.f7968b;
    }

    @Override // com.google.android.gms.measurement.internal.ef
    protected final boolean j() {
        return false;
    }

    private final void a(Activity activity, hk hkVar, boolean z) {
        hk hkVar2;
        hk hkVar3 = this.f7968b == null ? this.f7969c : this.f7968b;
        if (hkVar.f7949b == null) {
            hkVar2 = new hk(hkVar.f7948a, activity != null ? a(activity.getClass(), "Activity") : null, hkVar.f7950c, hkVar.e, hkVar.f);
        } else {
            hkVar2 = hkVar;
        }
        this.f7969c = this.f7968b;
        this.f7968b = hkVar2;
        this.s.z_().b(new hm(this, hkVar2, hkVar3, this.s.c().b(), z));
    }
}
