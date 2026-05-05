package com.google.firebase.messaging;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f10288a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f10289b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static com.google.android.gms.i.a f10290c;

    static ComponentName a(Context context, Intent intent) {
        synchronized (f10289b) {
            a(context);
            boolean zA = a(intent);
            a(intent, true);
            ComponentName componentNameStartService = context.startService(intent);
            if (componentNameStartService == null) {
                return null;
            }
            if (!zA) {
                f10290c.a(f10288a);
            }
            return componentNameStartService;
        }
    }

    private static void a(Context context) {
        if (f10290c == null) {
            com.google.android.gms.i.a aVar = new com.google.android.gms.i.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f10290c = aVar;
            aVar.a(true);
        }
    }

    private static void a(Intent intent, boolean z) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z);
    }

    static boolean a(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void b(Intent intent) {
        synchronized (f10289b) {
            if (f10290c != null && a(intent)) {
                a(intent, false);
                f10290c.a();
            }
        }
    }
}
