package com.google.android.gms.measurement.internal;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.f.j.mz;
import com.google.android.gms.f.j.nj;
import com.google.android.gms.f.j.pa;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class hc extends ef {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected hb f7931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final km f7932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f7933c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private fz f7934d;
    private final Set<ga> e;
    private boolean f;
    private final AtomicReference<String> g;
    private final Object h;
    private h i;
    private int j;
    private final AtomicLong k;
    private long l;
    private int m;
    private final kc n;

    protected hc(ey eyVar) {
        super(eyVar);
        this.e = new CopyOnWriteArraySet();
        this.h = new Object();
        this.f7933c = true;
        this.n = new gq(this);
        this.g = new AtomicReference<>();
        this.i = new h(null, null);
        this.j = 100;
        this.l = -1L;
        this.m = 100;
        this.k = new AtomicLong(0L);
        this.f7932b = new km(eyVar);
    }

    static /* synthetic */ void a(hc hcVar, h hVar, int i, long j, boolean z, boolean z2) {
        hcVar.u_();
        hcVar.k();
        if (j <= hcVar.l && h.a(hcVar.m, i)) {
            hcVar.s.y_().g().a("Dropped out-of-date consent setting, proposed settings", hVar);
            return;
        }
        ec ecVarM = hcVar.s.m();
        ey eyVar = ecVarM.s;
        ecVarM.u_();
        if (!ecVarM.a(i)) {
            hcVar.s.y_().g().a("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = ecVarM.b().edit();
        editorEdit.putString("consent_settings", hVar.c());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        hcVar.l = j;
        hcVar.m = i;
        hcVar.s.s().a(z);
        if (z2) {
            hcVar.s.s().a(new AtomicReference<>());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Boolean bool, boolean z) {
        u_();
        k();
        this.s.y_().J_().a("Setting app measurement enabled (FE)", bool);
        this.s.m().a(bool);
        if (z) {
            ec ecVarM = this.s.m();
            ey eyVar = ecVarM.s;
            ecVarM.u_();
            SharedPreferences.Editor editorEdit = ecVarM.b().edit();
            if (bool != null) {
                editorEdit.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit.remove("measurement_enabled_from_api");
            }
            editorEdit.apply();
        }
        if (this.s.E() || !(bool == null || bool.booleanValue())) {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        u_();
        String strA = this.s.m().h.a();
        if (strA != null) {
            if ("unset".equals(strA)) {
                a("app", "_npa", (Object) null, this.s.c().a());
            } else {
                a("app", "_npa", Long.valueOf(true != "true".equals(strA) ? 0L : 1L), this.s.c().a());
            }
        }
        if (!this.s.D() || !this.f7933c) {
            this.s.y_().J_().a("Updating Scion state (FE)");
            this.s.s().p();
            return;
        }
        this.s.y_().J_().a("Recording app launch after enabling measurement for the first time (FE)");
        s();
        nj.c();
        if (this.s.f().e(null, da.aj)) {
            this.s.t().f8078a.a();
        }
        this.s.z_().b(new gf(this));
    }

    public final int a(String str) {
        com.google.android.gms.common.internal.q.a(str);
        this.s.f();
        return 25;
    }

    public final ArrayList<Bundle> a(String str, String str2) {
        if (this.s.z_().d()) {
            this.s.y_().K_().a("Cannot get conditional user properties from analytics worker thread");
            return new ArrayList<>(0);
        }
        this.s.D_();
        if (b.a()) {
            this.s.y_().K_().a("Cannot get conditional user properties from main thread");
            return new ArrayList<>(0);
        }
        AtomicReference atomicReference = new AtomicReference();
        this.s.z_().a(atomicReference, 5000L, "get conditional user properties", new go(this, atomicReference, null, str, str2));
        List list = (List) atomicReference.get();
        if (list != null) {
            return kd.a((List<c>) list);
        }
        this.s.y_().K_().a("Timed out waiting for get conditional user properties", null);
        return new ArrayList<>();
    }

    public final Map<String, Object> a(String str, String str2, boolean z) {
        if (this.s.z_().d()) {
            this.s.y_().K_().a("Cannot get user properties from analytics worker thread");
            return Collections.emptyMap();
        }
        this.s.D_();
        if (b.a()) {
            this.s.y_().K_().a("Cannot get user properties from main thread");
            return Collections.emptyMap();
        }
        AtomicReference atomicReference = new AtomicReference();
        this.s.z_().a(atomicReference, 5000L, "get user properties", new gp(this, atomicReference, null, str, str2, z));
        List<jz> list = (List) atomicReference.get();
        if (list == null) {
            this.s.y_().K_().a("Timed out waiting for handle get user properties, includeInternal", Boolean.valueOf(z));
            return Collections.emptyMap();
        }
        androidx.b.a aVar = new androidx.b.a(list.size());
        for (jz jzVar : list) {
            Object objA = jzVar.a();
            if (objA != null) {
                aVar.put(jzVar.f8113b, objA);
            }
        }
        return aVar;
    }

    public final void a(long j) {
        this.g.set(null);
        this.s.z_().b(new gk(this, j));
    }

    final void a(long j, boolean z) {
        u_();
        k();
        this.s.y_().J_().a("Resetting analytics data (FE)");
        jg jgVarT = this.s.t();
        jgVarT.u_();
        jf jfVar = jgVarT.f8078a;
        jgVarT.f8079b.a();
        boolean zD = this.s.D();
        ec ecVarM = this.s.m();
        ecVarM.f7745c.a(j);
        if (!TextUtils.isEmpty(ecVarM.s.m().o.a())) {
            ecVarM.o.a(null);
        }
        nj.c();
        if (ecVarM.s.f().e(null, da.aj)) {
            ecVarM.j.a(0L);
        }
        if (!ecVarM.s.f().i()) {
            ecVarM.a(!zD);
        }
        ecVarM.p.a(null);
        ecVarM.q.a(0L);
        ecVarM.r.a(null);
        if (z) {
            this.s.s().o();
        }
        nj.c();
        if (this.s.f().e(null, da.aj)) {
            this.s.t().f8078a.a();
        }
        this.f7933c = !zD;
    }

    public final /* synthetic */ void a(Bundle bundle) {
        if (bundle == null) {
            this.s.m().r.a(new Bundle());
            return;
        }
        Bundle bundleA = this.s.m().r.a();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj != null && !(obj instanceof String) && !(obj instanceof Long) && !(obj instanceof Double)) {
                if (this.s.u().a(obj)) {
                    this.s.u().a(this.n, (String) null, 27, (String) null, (String) null, 0);
                }
                this.s.y_().j().a("Invalid default event parameter type. Name, value", str, obj);
            } else if (kd.h(str)) {
                this.s.y_().j().a("Invalid default event parameter name. Name", str);
            } else if (obj == null) {
                bundleA.remove(str);
            } else {
                kd kdVarU = this.s.u();
                this.s.f();
                if (kdVarU.a("param", str, 100, obj)) {
                    this.s.u().a(bundleA, str, obj);
                }
            }
        }
        this.s.u();
        int iA = this.s.f().a();
        if (bundleA.size() > iA) {
            int i = 0;
            for (String str2 : new TreeSet(bundleA.keySet())) {
                i++;
                if (i > iA) {
                    bundleA.remove(str2);
                }
            }
            this.s.u().a(this.n, (String) null, 26, (String) null, (String) null, 0);
            this.s.y_().j().a("Too many default event parameters set. Discarding beyond event parameter limit");
        }
        this.s.m().r.a(bundleA);
        this.s.s().a(bundleA);
    }

    public final void a(Bundle bundle, int i, long j) {
        k();
        String strB = h.b(bundle);
        if (strB != null) {
            this.s.y_().j().a("Ignoring invalid consent setting", strB);
            this.s.y_().j().a("Valid consent values are 'granted', 'denied'");
        }
        a(h.a(bundle), i, j);
    }

    public final void a(Bundle bundle, long j) {
        com.google.android.gms.common.internal.q.a(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            this.s.y_().i().a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        com.google.android.gms.common.internal.q.a(bundle2);
        fv.a(bundle2, "app_id", String.class, null);
        fv.a(bundle2, "origin", String.class, null);
        fv.a(bundle2, "name", String.class, null);
        fv.a(bundle2, "value", Object.class, null);
        fv.a(bundle2, "trigger_event_name", String.class, null);
        fv.a(bundle2, "trigger_timeout", Long.class, 0L);
        fv.a(bundle2, "timed_out_event_name", String.class, null);
        fv.a(bundle2, "timed_out_event_params", Bundle.class, null);
        fv.a(bundle2, "triggered_event_name", String.class, null);
        fv.a(bundle2, "triggered_event_params", Bundle.class, null);
        fv.a(bundle2, "time_to_live", Long.class, 0L);
        fv.a(bundle2, "expired_event_name", String.class, null);
        fv.a(bundle2, "expired_event_params", Bundle.class, null);
        com.google.android.gms.common.internal.q.a(bundle2.getString("name"));
        com.google.android.gms.common.internal.q.a(bundle2.getString("origin"));
        com.google.android.gms.common.internal.q.a(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        if (this.s.u().d(string) != 0) {
            this.s.y_().K_().a("Invalid conditional user property name", this.s.j().c(string));
            return;
        }
        if (this.s.u().a(string, obj) != 0) {
            this.s.y_().K_().a("Invalid conditional user property value", this.s.j().c(string), obj);
            return;
        }
        Object objC = this.s.u().c(string, obj);
        if (objC == null) {
            this.s.y_().K_().a("Unable to normalize conditional user property value", this.s.j().c(string), obj);
            return;
        }
        fv.a(bundle2, objC);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name"))) {
            this.s.f();
            if (j2 > 15552000000L || j2 < 1) {
                this.s.y_().K_().a("Invalid conditional user property timeout", this.s.j().c(string), Long.valueOf(j2));
                return;
            }
        }
        long j3 = bundle2.getLong("time_to_live");
        this.s.f();
        if (j3 > 15552000000L || j3 < 1) {
            this.s.y_().K_().a("Invalid conditional user property time to live", this.s.j().c(string), Long.valueOf(j3));
        } else {
            this.s.z_().b(new gl(this, bundle2));
        }
    }

    public final void a(fz fzVar) {
        fz fzVar2;
        u_();
        k();
        if (fzVar != null && fzVar != (fzVar2 = this.f7934d)) {
            com.google.android.gms.common.internal.q.a(fzVar2 == null, "EventInterceptor already set.");
        }
        this.f7934d = fzVar;
    }

    public final void a(ga gaVar) {
        k();
        com.google.android.gms.common.internal.q.a(gaVar);
        if (this.e.add(gaVar)) {
            return;
        }
        this.s.y_().i().a("OnEventListener already registered");
    }

    final void a(h hVar) {
        u_();
        boolean z = (hVar.e() && hVar.d()) || this.s.s().r();
        if (z != this.s.E()) {
            this.s.b(z);
            ec ecVarM = this.s.m();
            ey eyVar = ecVarM.s;
            ecVarM.u_();
            Boolean boolValueOf = ecVarM.b().contains("measurement_enabled_from_api") ? Boolean.valueOf(ecVarM.b().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                a(Boolean.valueOf(z), false);
            }
        }
    }

    public final void a(h hVar, int i, long j) {
        boolean z;
        boolean z2;
        h hVar2;
        boolean z3;
        k();
        if (i != -10 && hVar.a() == null && hVar.b() == null) {
            this.s.y_().j().a("Discarding empty consent settings");
            return;
        }
        synchronized (this.h) {
            z = true;
            z2 = false;
            if (h.a(i, this.j)) {
                boolean zC = hVar.c(this.i);
                if (hVar.e() && !this.i.e()) {
                    z2 = true;
                }
                h hVarB = hVar.b(this.i);
                this.i = hVarB;
                this.j = i;
                hVar2 = hVarB;
                z3 = z2;
                z2 = zC;
            } else {
                hVar2 = hVar;
                z3 = false;
                z = false;
            }
        }
        if (!z) {
            this.s.y_().g().a("Ignoring lower-priority consent settings, proposed settings", hVar2);
            return;
        }
        long andIncrement = this.k.getAndIncrement();
        if (z2) {
            this.g.set(null);
            this.s.z_().c(new gw(this, hVar2, j, i, andIncrement, z3));
        } else if (i == 30 || i == -10) {
            this.s.z_().c(new gx(this, hVar2, i, andIncrement, z3));
        } else {
            this.s.z_().b(new gy(this, hVar2, i, andIncrement, z3));
        }
    }

    public final void a(Boolean bool) {
        k();
        this.s.z_().b(new gv(this, bool));
    }

    final void a(String str, String str2, long j, Bundle bundle) {
        u_();
        a(str, str2, j, bundle, true, this.f7934d == null || kd.h(str2), true, null);
    }

    protected final void a(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        boolean z4;
        String str4;
        long j2;
        String str5;
        String str6;
        Bundle[] bundleArr;
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(bundle);
        u_();
        k();
        if (!this.s.D()) {
            this.s.y_().J_().a("Event not sent since app measurement is disabled");
            return;
        }
        List<String> listH = this.s.h().h();
        if (listH != null && !listH.contains(str2)) {
            this.s.y_().J_().a("Dropping non-safelisted event. event name, origin", str2, str);
            return;
        }
        if (!this.f) {
            this.f = true;
            try {
                try {
                    (!this.s.H() ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, this.s.O_().getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, this.s.O_());
                } catch (Exception e) {
                    this.s.y_().i().a("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                this.s.y_().g().a("Tag Manager is not found and thus will not be used");
            }
        }
        if ("_cmp".equals(str2) && bundle.containsKey("gclid")) {
            this.s.D_();
            a("auto", "_lgclid", bundle.getString("gclid"), this.s.c().a());
        }
        this.s.D_();
        if (z && kd.j(str2)) {
            this.s.u().a(bundle, this.s.m().r.a());
        }
        if (!z3) {
            this.s.D_();
            if (!"_iap".equals(str2)) {
                kd kdVarU = this.s.u();
                int i = 2;
                if (kdVarU.b("event", str2)) {
                    if (kdVarU.a("event", fw.f7849a, fw.f7850b, str2)) {
                        kdVarU.s.f();
                        if (kdVarU.a("event", 40, str2)) {
                            i = 0;
                        }
                    } else {
                        i = 13;
                    }
                }
                if (i != 0) {
                    this.s.y_().d().a("Invalid public event name. Event will not be logged (FE)", this.s.j().a(str2));
                    kd kdVarU2 = this.s.u();
                    this.s.f();
                    this.s.u().a(this.n, (String) null, i, "_ev", kdVarU2.a(str2, 40, true), str2 != null ? str2.length() : 0);
                    return;
                }
            }
        }
        pa.c();
        if (this.s.f().e(null, da.aA)) {
            this.s.D_();
            hk hkVarA = this.s.r().a(false);
            if (hkVarA != null && !bundle.containsKey("_sc")) {
                hkVarA.f7951d = true;
            }
            kd.a(hkVarA, bundle, z && !z3);
        } else {
            this.s.D_();
            hk hkVarA2 = this.s.r().a(false);
            if (hkVarA2 != null && !bundle.containsKey("_sc")) {
                hkVarA2.f7951d = true;
            }
            kd.a(hkVarA2, bundle, z && !z3);
        }
        boolean zEquals = "am".equals(str);
        boolean zH = kd.h(str2);
        if (!z || this.f7934d == null || zH) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                this.s.y_().J_().a("Passing event to registered event handler (FE)", this.s.j().a(str2), this.s.j().a(bundle));
                com.google.android.gms.common.internal.q.a(this.f7934d);
                this.f7934d.a(str, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        if (this.s.G()) {
            int iA = this.s.u().a(str2);
            if (iA != 0) {
                this.s.y_().d().a("Invalid event name. Event will not be logged (FE)", this.s.j().a(str2));
                kd kdVarU3 = this.s.u();
                this.s.f();
                this.s.u().a(this.n, str3, iA, "_ev", kdVarU3.a(str2, 40, true), str2 != null ? str2.length() : 0);
                return;
            }
            Bundle bundleA = this.s.u().a(str3, str2, bundle, com.google.android.gms.common.util.g.a((Object[]) new String[]{"_o", "_sn", "_sc", "_si"}), z3);
            com.google.android.gms.common.internal.q.a(bundleA);
            this.s.D_();
            if (this.s.r().a(false) != null && "_ae".equals(str2)) {
                je jeVar = this.s.t().f8079b;
                long jB = jeVar.f8075c.s.c().b();
                long j3 = jB - jeVar.f8074b;
                jeVar.f8074b = jB;
                if (j3 > 0) {
                    this.s.u().a(bundleA, j3);
                }
            }
            mz.c();
            if (this.s.f().e(null, da.ai)) {
                if (!"auto".equals(str) && "_ssr".equals(str2)) {
                    kd kdVarU4 = this.s.u();
                    String string = bundleA.getString("_ffr");
                    if (com.google.android.gms.common.util.o.a(string)) {
                        string = null;
                    } else if (string != null) {
                        string = string.trim();
                    }
                    if (kd.c(string, kdVarU4.s.m().o.a())) {
                        kdVarU4.s.y_().J_().a("Not logging duplicate session_start_with_rollout event");
                        return;
                    }
                    kdVarU4.s.m().o.a(string);
                } else if ("_ae".equals(str2)) {
                    String strA = this.s.u().s.m().o.a();
                    if (!TextUtils.isEmpty(strA)) {
                        bundleA.putString("_ffr", strA);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(bundleA);
            if (this.s.m().j.a() > 0 && this.s.m().a(j) && this.s.m().l.a()) {
                this.s.y_().h().a("Current session is expired, remove the session number, ID, and engagement time");
                str4 = "_ae";
                j2 = 0;
                a("auto", "_sid", (Object) null, this.s.c().a());
                a("auto", "_sno", (Object) null, this.s.c().a());
                a("auto", "_se", (Object) null, this.s.c().a());
            } else {
                str4 = "_ae";
                j2 = 0;
            }
            if (bundleA.getLong("extend_session", j2) == 1) {
                this.s.y_().h().a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                this.s.t().f8078a.a(j, true);
            }
            ArrayList arrayList2 = new ArrayList(bundleA.keySet());
            Collections.sort(arrayList2);
            int size = arrayList2.size();
            for (int i2 = 0; i2 < size; i2++) {
                String str7 = (String) arrayList2.get(i2);
                if (str7 != null) {
                    this.s.u();
                    Object obj = bundleA.get(str7);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList3 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList3.toArray(new Bundle[arrayList3.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleA.putParcelableArray(str7, bundleArr);
                    }
                }
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                Bundle bundleA2 = (Bundle) arrayList.get(i3);
                if (i3 != 0) {
                    str6 = "_ep";
                    str5 = str;
                } else {
                    str5 = str;
                    str6 = str2;
                }
                bundleA2.putString("_o", str5);
                if (z2) {
                    bundleA2 = this.s.u().a(bundleA2);
                }
                Bundle bundle2 = bundleA2;
                this.s.s().a(new u(str6, new s(bundle2), str, j), str3);
                if (!z4) {
                    Iterator<ga> it = this.e.iterator();
                    while (it.hasNext()) {
                        it.next().a(str, str2, new Bundle(bundle2), j);
                    }
                }
            }
            this.s.D_();
            if (this.s.r().a(false) == null || !str4.equals(str2)) {
                return;
            }
            this.s.t().f8079b.a(true, true, this.s.c().b());
        }
    }

    final void a(String str, String str2, long j, Object obj) {
        this.s.z_().b(new gj(this, str, str2, obj, j));
    }

    public final void a(String str, String str2, Bundle bundle) {
        long jA = this.s.c().a();
        com.google.android.gms.common.internal.q.a(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jA);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        this.s.z_().b(new gm(this, bundle2));
    }

    public final void a(String str, String str2, Bundle bundle, String str3) {
        ey.I();
        b("auto", str2, this.s.c().a(), bundle, false, true, true, str3);
    }

    public final void a(String str, String str2, Bundle bundle, boolean z, boolean z2, long j) {
        String str3 = str == null ? "app" : str;
        Bundle bundle2 = bundle == null ? new Bundle() : bundle;
        if (kd.c(str2, "screen_view")) {
            this.s.r().a(bundle2, j);
        } else {
            b(str3, str2, j, bundle2, z2, !z2 || this.f7934d == null || kd.h(str2), z, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a(java.lang.String r9, java.lang.String r10, java.lang.Object r11, long r12) {
        /*
            r8 = this;
            com.google.android.gms.common.internal.q.a(r9)
            com.google.android.gms.common.internal.q.a(r10)
            r8.u_()
            r8.k()
            java.lang.String r0 = "allow_personalized_ads"
            boolean r0 = r0.equals(r10)
            java.lang.String r1 = "_npa"
            if (r0 == 0) goto L64
            boolean r0 = r11 instanceof java.lang.String
            if (r0 == 0) goto L52
            r0 = r11
            java.lang.String r0 = (java.lang.String) r0
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto L52
            r10 = 1
            java.util.Locale r11 = java.util.Locale.ENGLISH
            java.lang.String r11 = r0.toLowerCase(r11)
            java.lang.String r0 = "false"
            boolean r11 = r0.equals(r11)
            r2 = 1
            if (r10 == r11) goto L37
            r10 = 0
            goto L38
        L37:
            r10 = r2
        L38:
            java.lang.Long r11 = java.lang.Long.valueOf(r10)
            com.google.android.gms.measurement.internal.ey r10 = r8.s
            com.google.android.gms.measurement.internal.ec r10 = r10.m()
            com.google.android.gms.measurement.internal.eb r10 = r10.h
            long r4 = r11.longValue()
            int r6 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r6 != 0) goto L4e
            java.lang.String r0 = "true"
        L4e:
            r10.a(r0)
            goto L61
        L52:
            if (r11 != 0) goto L64
            com.google.android.gms.measurement.internal.ey r10 = r8.s
            com.google.android.gms.measurement.internal.ec r10 = r10.m()
            com.google.android.gms.measurement.internal.eb r10 = r10.h
            java.lang.String r0 = "unset"
            r10.a(r0)
        L61:
            r6 = r11
            r3 = r1
            goto L66
        L64:
            r3 = r10
            r6 = r11
        L66:
            com.google.android.gms.measurement.internal.ey r10 = r8.s
            boolean r10 = r10.D()
            if (r10 != 0) goto L7e
            com.google.android.gms.measurement.internal.ey r9 = r8.s
            com.google.android.gms.measurement.internal.dn r9 = r9.y_()
            com.google.android.gms.measurement.internal.dl r9 = r9.h()
            java.lang.String r10 = "User property not set since app measurement is disabled"
            r9.a(r10)
            return
        L7e:
            com.google.android.gms.measurement.internal.ey r10 = r8.s
            boolean r10 = r10.G()
            if (r10 != 0) goto L87
            return
        L87:
            com.google.android.gms.measurement.internal.jz r10 = new com.google.android.gms.measurement.internal.jz
            r2 = r10
            r4 = r12
            r7 = r9
            r2.<init>(r3, r4, r6, r7)
            com.google.android.gms.measurement.internal.ey r9 = r8.s
            com.google.android.gms.measurement.internal.ir r9 = r9.s()
            r9.a(r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.hc.a(java.lang.String, java.lang.String, java.lang.Object, long):void");
    }

    public final void a(String str, String str2, Object obj, boolean z) {
        a("auto", "_ldl", obj, true, this.s.c().a());
    }

    public final void b(Bundle bundle) {
        a(bundle, this.s.c().a());
    }

    public final void b(ga gaVar) {
        k();
        com.google.android.gms.common.internal.q.a(gaVar);
        if (this.e.remove(gaVar)) {
            return;
        }
        this.s.y_().i().a("OnEventListener had not been registered");
    }

    final void b(String str) {
        this.g.set(str);
    }

    protected final void b(String str, String str2, long j, Bundle bundle, boolean z, boolean z2, boolean z3, String str3) {
        Bundle bundle2 = new Bundle(bundle);
        for (String str4 : bundle2.keySet()) {
            Object obj = bundle2.get(str4);
            if (obj instanceof Bundle) {
                bundle2.putBundle(str4, new Bundle((Bundle) obj));
            } else {
                int i = 0;
                if (obj instanceof Parcelable[]) {
                    Parcelable[] parcelableArr = (Parcelable[]) obj;
                    while (i < parcelableArr.length) {
                        Parcelable parcelable = parcelableArr[i];
                        if (parcelable instanceof Bundle) {
                            parcelableArr[i] = new Bundle((Bundle) parcelable);
                        }
                        i++;
                    }
                } else if (obj instanceof List) {
                    List list = (List) obj;
                    while (i < list.size()) {
                        Object obj2 = list.get(i);
                        if (obj2 instanceof Bundle) {
                            list.set(i, new Bundle((Bundle) obj2));
                        }
                        i++;
                    }
                }
            }
        }
        this.s.z_().b(new gi(this, str, str2, j, bundle2, z, z2, z3, str3));
    }

    public final void b(String str, String str2, Bundle bundle) {
        a(str, str2, bundle, true, true, this.s.c().a());
    }

    final void c(String str, String str2, Bundle bundle) {
        u_();
        a(str, str2, this.s.c().a(), bundle);
    }

    public final Boolean d() {
        AtomicReference atomicReference = new AtomicReference();
        return (Boolean) this.s.z_().a(atomicReference, 15000L, "boolean test flag value", new gn(this, atomicReference));
    }

    public final Double f() {
        AtomicReference atomicReference = new AtomicReference();
        return (Double) this.s.z_().a(atomicReference, 15000L, "double test flag value", new gu(this, atomicReference));
    }

    public final Integer g() {
        AtomicReference atomicReference = new AtomicReference();
        return (Integer) this.s.z_().a(atomicReference, 15000L, "int test flag value", new gt(this, atomicReference));
    }

    public final Long h() {
        AtomicReference atomicReference = new AtomicReference();
        return (Long) this.s.z_().a(atomicReference, 15000L, "long test flag value", new gs(this, atomicReference));
    }

    @Override // com.google.android.gms.measurement.internal.ef
    protected final boolean j() {
        return false;
    }

    public final String o() {
        return this.g.get();
    }

    public final String p() {
        hk hkVarD = this.s.r().d();
        if (hkVarD != null) {
            return hkVarD.f7949b;
        }
        return null;
    }

    public final String q() {
        hk hkVarD = this.s.r().d();
        if (hkVarD != null) {
            return hkVarD.f7948a;
        }
        return null;
    }

    public final String r() {
        AtomicReference atomicReference = new AtomicReference();
        return (String) this.s.z_().a(atomicReference, 15000L, "String test flag value", new gr(this, atomicReference));
    }

    public final void s() {
        u_();
        k();
        if (this.s.G()) {
            if (this.s.f().e(null, da.Z)) {
                g gVarF = this.s.f();
                gVarF.s.D_();
                Boolean boolC = gVarF.c("google_analytics_deferred_deep_link_enabled");
                if (boolC != null && boolC.booleanValue()) {
                    this.s.y_().J_().a("Deferred Deep Link feature enabled.");
                    this.s.z_().b(new Runnable() { // from class: com.google.android.gms.measurement.internal.gc
                        @Override // java.lang.Runnable
                        public final void run() {
                            hc hcVar = this.f7866a;
                            hcVar.u_();
                            if (hcVar.s.m().m.a()) {
                                hcVar.s.y_().J_().a("Deferred Deep Link already retrieved. Not fetching again.");
                                return;
                            }
                            long jA = hcVar.s.m().n.a();
                            hcVar.s.m().n.a(1 + jA);
                            hcVar.s.f();
                            if (jA < 5) {
                                hcVar.s.B();
                            } else {
                                hcVar.s.y_().i().a("Permanently failed to retrieve Deferred Deep Link. Reached maximum retries.");
                                hcVar.s.m().m.a(true);
                            }
                        }
                    });
                }
            }
            this.s.s().f();
            this.f7933c = false;
            ec ecVarM = this.s.m();
            ecVarM.u_();
            String string = ecVarM.b().getString("previous_os_version", null);
            ecVarM.s.g().m();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = ecVarM.b().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            this.s.g().m();
            if (string.equals(Build.VERSION.RELEASE)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            c("auto", "_ou", bundle);
        }
    }

    public final void t() {
        if (!(this.s.O_().getApplicationContext() instanceof Application) || this.f7931a == null) {
            return;
        }
        ((Application) this.s.O_().getApplicationContext()).unregisterActivityLifecycleCallbacks(this.f7931a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r16, java.lang.String r17, java.lang.Object r18, boolean r19, long r20) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.hc.a(java.lang.String, java.lang.String, java.lang.Object, boolean, long):void");
    }
}
