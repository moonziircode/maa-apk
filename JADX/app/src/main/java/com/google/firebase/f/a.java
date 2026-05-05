package com.google.firebase.f;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.firebase.c.c;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f10097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f10098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f10099d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f10096a = contextA;
        this.f10097b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f10098c = cVar;
        this.f10099d = c();
    }

    private static Context a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : androidx.core.content.a.c(context);
    }

    public synchronized boolean a() {
        return this.f10099d;
    }

    private boolean b() {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = this.f10096a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f10096a.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private boolean c() {
        if (this.f10097b.contains("firebase_data_collection_default_enabled")) {
            return this.f10097b.getBoolean("firebase_data_collection_default_enabled", true);
        }
        return b();
    }
}
