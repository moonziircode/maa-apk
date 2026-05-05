package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.measurement.internal.fv;
import com.google.android.gms.measurement.internal.fw;
import com.google.android.gms.measurement.internal.fy;
import com.google.android.gms.measurement.internal.hj;
import com.google.firebase.analytics.connector.a;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set<String> f9546a = new HashSet(Arrays.asList("_in", "_xa", "_xu", "_aq", "_aa", "_ai", "_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f9547b = Arrays.asList("_e", "_f", "_iap", "_s", "_au", "_ui", "_cd");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<String> f9548c = Arrays.asList("auto", "app", "am");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<String> f9549d = Arrays.asList("_r", "_dbg");
    private static final List<String> e = Arrays.asList((String[]) com.google.android.gms.common.util.b.a(fy.f7857a, fy.f7858b));
    private static final List<String> f = Arrays.asList("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");

    public static Bundle a(a.c cVar) {
        Bundle bundle = new Bundle();
        if (cVar.f9534a != null) {
            bundle.putString("origin", cVar.f9534a);
        }
        if (cVar.f9535b != null) {
            bundle.putString("name", cVar.f9535b);
        }
        if (cVar.f9536c != null) {
            fv.a(bundle, cVar.f9536c);
        }
        if (cVar.f9537d != null) {
            bundle.putString("trigger_event_name", cVar.f9537d);
        }
        bundle.putLong("trigger_timeout", cVar.e);
        if (cVar.f != null) {
            bundle.putString("timed_out_event_name", cVar.f);
        }
        if (cVar.g != null) {
            bundle.putBundle("timed_out_event_params", cVar.g);
        }
        if (cVar.h != null) {
            bundle.putString("triggered_event_name", cVar.h);
        }
        if (cVar.i != null) {
            bundle.putBundle("triggered_event_params", cVar.i);
        }
        bundle.putLong("time_to_live", cVar.j);
        if (cVar.k != null) {
            bundle.putString("expired_event_name", cVar.k);
        }
        if (cVar.l != null) {
            bundle.putBundle("expired_event_params", cVar.l);
        }
        bundle.putLong("creation_timestamp", cVar.m);
        bundle.putBoolean("active", cVar.n);
        bundle.putLong("triggered_timestamp", cVar.o);
        return bundle;
    }

    public static a.c a(Bundle bundle) {
        q.a(bundle);
        a.c cVar = new a.c();
        cVar.f9534a = (String) q.a((String) fv.a(bundle, "origin", String.class, null));
        cVar.f9535b = (String) q.a((String) fv.a(bundle, "name", String.class, null));
        cVar.f9536c = fv.a(bundle, "value", Object.class, null);
        cVar.f9537d = (String) fv.a(bundle, "trigger_event_name", String.class, null);
        cVar.e = ((Long) fv.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
        cVar.f = (String) fv.a(bundle, "timed_out_event_name", String.class, null);
        cVar.g = (Bundle) fv.a(bundle, "timed_out_event_params", Bundle.class, null);
        cVar.h = (String) fv.a(bundle, "triggered_event_name", String.class, null);
        cVar.i = (Bundle) fv.a(bundle, "triggered_event_params", Bundle.class, null);
        cVar.j = ((Long) fv.a(bundle, "time_to_live", Long.class, 0L)).longValue();
        cVar.k = (String) fv.a(bundle, "expired_event_name", String.class, null);
        cVar.l = (Bundle) fv.a(bundle, "expired_event_params", Bundle.class, null);
        cVar.n = ((Boolean) fv.a(bundle, "active", Boolean.class, false)).booleanValue();
        cVar.m = ((Long) fv.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
        cVar.o = ((Long) fv.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        return cVar;
    }

    public static String a(String str) {
        String strA = fw.a(str);
        return strA != null ? strA : str;
    }

    public static void a(String str, String str2, Bundle bundle) {
        if ("clx".equals(str) && "_ae".equals(str2)) {
            bundle.putLong("_r", 1L);
        }
    }

    public static boolean a(String str, Bundle bundle) {
        if (f9547b.contains(str)) {
            return false;
        }
        if (bundle == null) {
            return true;
        }
        Iterator<String> it = f9549d.iterator();
        while (it.hasNext()) {
            if (bundle.containsKey(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            return str.equals("fcm") || str.equals("frc");
        }
        if ("_ln".equals(str2)) {
            return str.equals("fcm") || str.equals("fiam");
        }
        if (e.contains(str2)) {
            return false;
        }
        Iterator<String> it = f.iterator();
        while (it.hasNext()) {
            if (str2.matches(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(a.c cVar) {
        String str;
        if (cVar == null || (str = cVar.f9534a) == null || str.isEmpty()) {
            return false;
        }
        if ((cVar.f9536c != null && hj.a(cVar.f9536c) == null) || !c(str) || !a(str, cVar.f9535b)) {
            return false;
        }
        if (cVar.k != null && (!a(cVar.k, cVar.l) || !b(str, cVar.k, cVar.l))) {
            return false;
        }
        if (cVar.h != null && (!a(cVar.h, cVar.i) || !b(str, cVar.h, cVar.i))) {
            return false;
        }
        if (cVar.f != null) {
            return a(cVar.f, cVar.g) && b(str, cVar.f, cVar.g);
        }
        return true;
    }

    public static boolean b(String str) {
        return !f9546a.contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.lang.String r4, java.lang.String r5, android.os.Bundle r6) {
        /*
            java.lang.String r0 = "_cmp"
            boolean r5 = r0.equals(r5)
            r0 = 1
            if (r5 != 0) goto La
            return r0
        La:
            boolean r5 = c(r4)
            r1 = 0
            if (r5 != 0) goto L12
            return r1
        L12:
            if (r6 != 0) goto L15
            return r1
        L15:
            java.util.List<java.lang.String> r5 = com.google.firebase.analytics.connector.internal.b.f9549d
            java.util.Iterator r5 = r5.iterator()
        L1b:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = r6.containsKey(r2)
            if (r2 == 0) goto L1b
            return r1
        L2e:
            int r5 = r4.hashCode()
            r2 = 101200(0x18b50, float:1.41811E-40)
            r3 = 2
            if (r5 == r2) goto L57
            r2 = 101230(0x18b6e, float:1.41853E-40)
            if (r5 == r2) goto L4d
            r2 = 3142703(0x2ff42f, float:4.403865E-39)
            if (r5 == r2) goto L43
            goto L61
        L43:
            java.lang.String r5 = "fiam"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L61
            r4 = 2
            goto L62
        L4d:
            java.lang.String r5 = "fdl"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L61
            r4 = 1
            goto L62
        L57:
            java.lang.String r5 = "fcm"
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L61
            r4 = 0
            goto L62
        L61:
            r4 = -1
        L62:
            java.lang.String r5 = "_cis"
            if (r4 == 0) goto L77
            if (r4 == r0) goto L71
            if (r4 == r3) goto L6b
            return r1
        L6b:
            java.lang.String r4 = "fiam_integration"
            r6.putString(r5, r4)
            return r0
        L71:
            java.lang.String r4 = "fdl_integration"
            r6.putString(r5, r4)
            return r0
        L77:
            java.lang.String r4 = "fcm_integration"
            r6.putString(r5, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.analytics.connector.internal.b.b(java.lang.String, java.lang.String, android.os.Bundle):boolean");
    }

    public static boolean c(String str) {
        return !f9548c.contains(str);
    }
}
