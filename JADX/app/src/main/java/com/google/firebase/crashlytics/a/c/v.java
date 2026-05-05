package com.google.firebase.crashlytics.a.c;

import android.content.Context;
import com.karumi.dexter.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f9760a;

    v() {
    }

    synchronized String a(Context context) {
        if (this.f9760a == null) {
            this.f9760a = b(context);
        }
        return BuildConfig.FLAVOR.equals(this.f9760a) ? null : this.f9760a;
    }

    private static String b(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName == null ? BuildConfig.FLAVOR : installerPackageName;
    }
}
