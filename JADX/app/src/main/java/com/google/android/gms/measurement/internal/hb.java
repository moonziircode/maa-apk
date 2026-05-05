package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class hb implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hc f7930a;

    /* synthetic */ hb(hc hcVar, ha haVar) {
        this.f7930a = hcVar;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        ey eyVar;
        Uri data;
        try {
            try {
                this.f7930a.s.y_().h().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    eyVar = this.f7930a.s;
                } else {
                    this.f7930a.s.u();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    boolean z = true;
                    String str = true != ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "auto" : "gs";
                    String queryParameter = data.getQueryParameter("referrer");
                    if (bundle != null) {
                        z = false;
                    }
                    this.f7930a.s.z_().b(new gz(this, z, data, str, queryParameter));
                    eyVar = this.f7930a.s;
                }
            } catch (RuntimeException e) {
                this.f7930a.s.y_().K_().a("Throwable caught in onActivityCreated", e);
                eyVar = this.f7930a.s;
            }
            eyVar.r().a(activity, bundle);
        } catch (Throwable th) {
            this.f7930a.s.r().a(activity, bundle);
            throw th;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f7930a.s.r().a(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f7930a.s.r().b(activity);
        jg jgVarT = this.f7930a.s.t();
        jgVarT.s.z_().b(new iz(jgVarT, jgVarT.s.c().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        jg jgVarT = this.f7930a.s.t();
        jgVarT.s.z_().b(new iy(jgVarT, jgVarT.s.c().b()));
        this.f7930a.s.r().c(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f7930a.s.r().b(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
