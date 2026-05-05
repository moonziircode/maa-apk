package com.google.android.gms.d;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static i f5281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ScheduledExecutorService f5283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j f5284d = new j(this);
    private int e = 1;

    public static synchronized i a(Context context) {
        if (f5281a == null) {
            f5281a = new i(context, com.google.android.gms.f.e.a.a().a(1, new com.google.android.gms.common.util.a.a("MessengerIpcClient"), com.google.android.gms.f.e.f.f5716b));
        }
        return f5281a;
    }

    private i(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f5283c = scheduledExecutorService;
        this.f5282b = context.getApplicationContext();
    }

    public final com.google.android.gms.j.l<Void> a(int i, Bundle bundle) {
        return a(new r(a(), 2, bundle));
    }

    public final com.google.android.gms.j.l<Bundle> b(int i, Bundle bundle) {
        return a(new w(a(), 1, bundle));
    }

    private final synchronized <T> com.google.android.gms.j.l<T> a(u<T> uVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(uVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 9);
            sb.append("Queueing ");
            sb.append(strValueOf);
            Log.d("MessengerIpcClient", sb.toString());
        }
        if (!this.f5284d.a((u<?>) uVar)) {
            j jVar = new j(this);
            this.f5284d = jVar;
            jVar.a((u<?>) uVar);
        }
        return uVar.f5301b.a();
    }

    private final synchronized int a() {
        int i;
        i = this.e;
        this.e = i + 1;
        return i;
    }
}
