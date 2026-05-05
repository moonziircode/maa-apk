package com.google.android.gms.common.c;

import android.content.Context;
import com.google.android.gms.common.util.m;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f5078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f5079b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f5078a;
        if (context2 != null && (bool = f5079b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f5079b = null;
        if (m.h()) {
            f5079b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f5079b = true;
            } catch (ClassNotFoundException unused) {
                f5079b = false;
            }
        }
        f5078a = applicationContext;
        return f5079b.booleanValue();
    }
}
