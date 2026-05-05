package com.google.android.gms.f.j;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class cw {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile cw f5923c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final com.google.android.gms.common.util.f f5924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final ExecutorService f5925b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5926d;
    private final com.google.android.gms.measurement.a.a e;
    private final List<Pair<com.google.android.gms.measurement.internal.ga, cm>> f;
    private int g;
    private boolean h;
    private final String i;
    private volatile bf j;

    protected cw(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !b(str2, str3)) {
            this.f5926d = "FA";
        } else {
            this.f5926d = str;
        }
        this.f5924a = com.google.android.gms.common.util.i.d();
        this.f5925b = az.a().a(new cf(this), 1);
        this.e = new com.google.android.gms.measurement.a.a(this);
        this.f = new ArrayList();
        try {
            if (com.google.android.gms.measurement.internal.hj.a(context, "google_app_id", com.google.android.gms.measurement.internal.eq.a(context)) != null && !g()) {
                this.i = null;
                this.h = true;
                Log.w(this.f5926d, "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Remove this value or add Google Analytics for Firebase to resume data collection.");
                return;
            }
        } catch (IllegalStateException unused) {
        }
        if (b(str2, str3)) {
            this.i = str2;
        } else {
            this.i = "fa";
            if (str2 == null || str3 == null) {
                if ((str2 == null) ^ (str3 == null)) {
                    Log.w(this.f5926d, "Specified origin or custom app id is null. Both parameters will be ignored.");
                }
            } else {
                Log.v(this.f5926d, "Deferring to Google Analytics for Firebase for event data collection. https://goo.gl/J1sWQy");
            }
        }
        a(new bu(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w(this.f5926d, "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new cv(this));
        }
    }

    public static cw a(Context context, String str, String str2, String str3, Bundle bundle) {
        com.google.android.gms.common.internal.q.a(context);
        if (f5923c == null) {
            synchronized (cw.class) {
                if (f5923c == null) {
                    f5923c = new cw(context, str, str2, str3, bundle);
                }
            }
        }
        return f5923c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(cl clVar) {
        this.f5925b.execute(clVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Exception exc, boolean z, boolean z2) {
        this.h |= z;
        if (z) {
            Log.w(this.f5926d, "Data collection startup failed. No data will be collected.", exc);
            return;
        }
        if (z2) {
            a(5, "Error with data collection. Data lost.", exc, (Object) null, (Object) null);
        }
        Log.w(this.f5926d, "Error with data collection. Data lost.", exc);
    }

    private final void a(String str, String str2, Bundle bundle, boolean z, boolean z2, Long l) {
        a(new cj(this, l, str, str2, bundle, z, z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean b(String str, String str2) {
        return (str2 == null || str == null || g()) ? false : true;
    }

    protected static final boolean g() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final int a(String str) {
        bb bbVar = new bb();
        a(new cg(this, str, bbVar));
        Integer num = (Integer) bb.a(bbVar.a(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final long a() {
        bb bbVar = new bb();
        a(new ca(this, bbVar));
        Long l = (Long) bb.a(bbVar.a(500L), Long.class);
        if (l != null) {
            return l.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.f5924a.a()).nextLong();
        int i = this.g + 1;
        this.g = i;
        return jNextLong + ((long) i);
    }

    protected final bf a(Context context, boolean z) {
        try {
            return be.asInterface(DynamiteModule.a(context, DynamiteModule.f, ModuleDescriptor.MODULE_ID).a("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.a e) {
            a((Exception) e, true, false);
            return null;
        }
    }

    public final List<Bundle> a(String str, String str2) {
        bb bbVar = new bb();
        a(new bs(this, str, str2, bbVar));
        List<Bundle> list = (List) bb.a(bbVar.a(5000L), List.class);
        return list == null ? Collections.emptyList() : list;
    }

    public final Map<String, Object> a(String str, String str2, boolean z) {
        bb bbVar = new bb();
        a(new cd(this, str, str2, z, bbVar));
        Bundle bundleA = bbVar.a(5000L);
        if (bundleA == null || bundleA.size() == 0) {
            return Collections.emptyMap();
        }
        HashMap map = new HashMap(bundleA.size());
        for (String str3 : bundleA.keySet()) {
            Object obj = bundleA.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void a(int i, String str, Object obj, Object obj2, Object obj3) {
        a(new ce(this, false, 5, str, obj, null, null));
    }

    public final void a(Activity activity, String str, String str2) {
        a(new bt(this, activity, str, str2));
    }

    public final void a(Bundle bundle) {
        a(new bq(this, bundle));
    }

    public final void a(com.google.android.gms.measurement.internal.ga gaVar) {
        com.google.android.gms.common.internal.q.a(gaVar);
        synchronized (this.f) {
            for (int i = 0; i < this.f.size(); i++) {
                if (gaVar.equals(this.f.get(i).first)) {
                    Log.w(this.f5926d, "OnEventListener already registered.");
                    return;
                }
            }
            cm cmVar = new cm(gaVar);
            this.f.add(new Pair<>(gaVar, cmVar));
            if (this.j != null) {
                try {
                    this.j.registerOnMeasurementEventListener(cmVar);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                    Log.w(this.f5926d, "Failed to register event listener on calling thread. Trying again on the dynamite thread.");
                }
            }
            a(new ci(this, cmVar));
        }
    }

    public final void a(String str, Bundle bundle) {
        a(null, str, bundle, false, true, null);
    }

    public final void a(String str, String str2, Bundle bundle) {
        a(new br(this, str, str2, bundle));
    }

    public final void a(String str, String str2, Object obj, boolean z) {
        a(new ck(this, str, str2, obj, z));
    }

    public final void a(boolean z) {
        a(new ch(this, z));
    }

    public final com.google.android.gms.measurement.a.a b() {
        return this.e;
    }

    public final void b(String str) {
        a(new bv(this, str));
    }

    public final void b(String str, String str2, Bundle bundle) {
        a(str, str2, bundle, true, true, null);
    }

    public final String c() {
        bb bbVar = new bb();
        a(new bz(this, bbVar));
        return bbVar.b(50L);
    }

    public final void c(String str) {
        a(new bw(this, str));
    }

    public final String d() {
        bb bbVar = new bb();
        a(new cc(this, bbVar));
        return bbVar.b(500L);
    }

    public final String e() {
        bb bbVar = new bb();
        a(new cb(this, bbVar));
        return bbVar.b(500L);
    }

    public final String f() {
        bb bbVar = new bb();
        a(new by(this, bbVar));
        return bbVar.b(500L);
    }
}
