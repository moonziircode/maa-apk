package com.google.firebase.perf.metrics;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.google.firebase.perf.d.d;
import com.google.firebase.perf.e.b;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.f.u;
import com.google.firebase.perf.provider.FirebasePerfProvider;
import com.google.firebase.perf.session.SessionManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class AppStartTrace implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f10488a = TimeUnit.MINUTES.toMicros(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile AppStartTrace f10489b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f10491d;
    private final com.google.firebase.perf.e.a e;
    private Context f;
    private WeakReference<Activity> g;
    private WeakReference<Activity> h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f10490c = false;
    private boolean i = false;
    private g j = null;
    private g k = null;
    private g l = null;
    private boolean m = false;

    public static void setLauncherActivityOnCreateTime(String str) {
    }

    public static void setLauncherActivityOnResumeTime(String str) {
    }

    public static void setLauncherActivityOnStartTime(String str) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    public static AppStartTrace a() {
        return f10489b != null ? f10489b : a(d.a(), new com.google.firebase.perf.e.a());
    }

    static AppStartTrace a(d dVar, com.google.firebase.perf.e.a aVar) {
        if (f10489b == null) {
            synchronized (AppStartTrace.class) {
                if (f10489b == null) {
                    f10489b = new AppStartTrace(dVar, aVar);
                }
            }
        }
        return f10489b;
    }

    AppStartTrace(d dVar, com.google.firebase.perf.e.a aVar) {
        this.f10491d = dVar;
        this.e = aVar;
    }

    public synchronized void a(Context context) {
        if (this.f10490c) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext instanceof Application) {
            ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
            this.f10490c = true;
            this.f = applicationContext;
        }
    }

    public synchronized void b() {
        if (this.f10490c) {
            ((Application) this.f).unregisterActivityLifecycleCallbacks(this);
            this.f10490c = false;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityCreated(Activity activity, Bundle bundle) {
        if (!this.m && this.j == null) {
            this.g = new WeakReference<>(activity);
            this.j = this.e.a();
            if (FirebasePerfProvider.getAppStartTime().a(this.j) > f10488a) {
                this.i = true;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStarted(Activity activity) {
        if (!this.m && this.k == null && !this.i) {
            this.k = this.e.a();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityResumed(Activity activity) {
        if (!this.m && this.l == null && !this.i) {
            this.h = new WeakReference<>(activity);
            this.l = this.e.a();
            g appStartTime = FirebasePerfProvider.getAppStartTime();
            com.google.firebase.perf.c.a.a().a("onResume(): " + activity.getClass().getName() + ": " + appStartTime.a(this.l) + " microseconds");
            u.a aVarB = u.i().a(b.EnumC0230b.APP_START_TRACE_NAME.toString()).a(appStartTime.b()).b(appStartTime.a(this.l));
            ArrayList arrayList = new ArrayList(3);
            arrayList.add(u.i().a(b.EnumC0230b.ON_CREATE_TRACE_NAME.toString()).a(appStartTime.b()).b(appStartTime.a(this.j)).q());
            u.a aVarI = u.i();
            aVarI.a(b.EnumC0230b.ON_START_TRACE_NAME.toString()).a(this.j.b()).b(this.j.a(this.k));
            arrayList.add(aVarI.q());
            u.a aVarI2 = u.i();
            aVarI2.a(b.EnumC0230b.ON_RESUME_TRACE_NAME.toString()).a(this.k.b()).b(this.k.a(this.l));
            arrayList.add(aVarI2.q());
            aVarB.a(arrayList).a(SessionManager.getInstance().perfSession().g());
            this.f10491d.a((u) aVarB.q(), com.google.firebase.perf.f.g.FOREGROUND_BACKGROUND);
            if (this.f10490c) {
                b();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public synchronized void onActivityStopped(Activity activity) {
    }

    public static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AppStartTrace f10492a;

        public a(AppStartTrace appStartTrace) {
            this.f10492a = appStartTrace;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f10492a.j == null) {
                this.f10492a.m = true;
            }
        }
    }
}
