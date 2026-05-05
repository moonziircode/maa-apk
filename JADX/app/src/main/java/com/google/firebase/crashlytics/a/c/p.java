package com.google.firebase.crashlytics.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    com.google.android.gms.j.m<Void> f9737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f9738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f9739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.b f9740d;
    private final Object e;
    private boolean f;
    private Boolean g;
    private final com.google.android.gms.j.m<Void> h;

    public p(com.google.firebase.b bVar) {
        Object obj = new Object();
        this.e = obj;
        this.f9737a = new com.google.android.gms.j.m<>();
        this.f9738b = false;
        this.f = false;
        this.h = new com.google.android.gms.j.m<>();
        Context contextA = bVar.a();
        this.f9740d = bVar;
        this.f9739c = g.a(contextA);
        Boolean boolD = d();
        this.g = boolD == null ? a(contextA) : boolD;
        synchronized (obj) {
            if (a()) {
                this.f9737a.b((Void) null);
                this.f9738b = true;
            }
        }
    }

    public synchronized boolean a() {
        boolean zE;
        Boolean bool = this.g;
        if (bool != null) {
            zE = bool.booleanValue();
        } else {
            zE = this.f9740d.e();
        }
        b(zE);
        return zE;
    }

    public synchronized void a(Boolean bool) {
        if (bool != null) {
            try {
                this.f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = bool != null ? bool : a(this.f9740d.a());
        a(this.f9739c, bool);
        synchronized (this.e) {
            if (a()) {
                if (!this.f9738b) {
                    this.f9737a.b((Void) null);
                    this.f9738b = true;
                }
            } else if (this.f9738b) {
                this.f9737a = new com.google.android.gms.j.m<>();
                this.f9738b = false;
            }
        }
    }

    public com.google.android.gms.j.l<Void> b() {
        com.google.android.gms.j.l<Void> lVarA;
        synchronized (this.e) {
            lVarA = this.f9737a.a();
        }
        return lVarA;
    }

    public com.google.android.gms.j.l<Void> c() {
        return ad.a(this.h.a(), b());
    }

    public void a(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.b((Void) null);
    }

    private void b(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        com.google.firebase.crashlytics.a.c.a().a(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    private Boolean d() {
        if (!this.f9739c.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.f9739c.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private Boolean a(Context context) {
        Boolean boolB = b(context);
        if (boolB == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolB));
    }

    private static Boolean b(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            com.google.firebase.crashlytics.a.c.a().e("Could not read data collection permission from manifest", e);
            return null;
        }
    }

    private static void a(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.commit();
    }
}
