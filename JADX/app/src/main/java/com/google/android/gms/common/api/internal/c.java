package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final c f5018a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f5019b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f5020c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<a> f5021d = new ArrayList<>();
    private boolean e = false;

    public interface a {
        void a(boolean z);
    }

    private c() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    public static c a() {
        return f5018a;
    }

    public static void a(Application application) {
        c cVar = f5018a;
        synchronized (cVar) {
            if (!cVar.e) {
                application.registerActivityLifecycleCallbacks(cVar);
                application.registerComponentCallbacks(cVar);
                cVar.e = true;
            }
        }
    }

    public final boolean a(boolean z) {
        if (!this.f5020c.get()) {
            if (!com.google.android.gms.common.util.m.b()) {
                return z;
            }
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (!this.f5020c.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                this.f5019b.set(true);
            }
        }
        return b();
    }

    public final boolean b() {
        return this.f5019b.get();
    }

    public final void a(a aVar) {
        synchronized (f5018a) {
            this.f5021d.add(aVar);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f5019b.compareAndSet(true, false);
        this.f5020c.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f5019b.compareAndSet(true, false);
        this.f5020c.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f5019b.compareAndSet(false, true)) {
            this.f5020c.set(true);
            b(true);
        }
    }

    private final void b(boolean z) {
        synchronized (f5018a) {
            ArrayList<a> arrayList = this.f5021d;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                a aVar = arrayList.get(i);
                i++;
                aVar.a(z);
            }
        }
    }
}
