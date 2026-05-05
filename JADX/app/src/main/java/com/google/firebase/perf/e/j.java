package com.google.firebase.perf.e;

import android.content.Context;
import android.content.pm.PackageManager;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes2.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f10447a;

    public static int a(long j) {
        if (j > 2147483647L) {
            return Reader.READ_DONE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static String a(String str) {
        HttpUrl httpUrlC = HttpUrl.c(str);
        return httpUrlC != null ? httpUrlC.l().g(BuildConfig.FLAVOR).h(BuildConfig.FLAVOR).j(null).l(null).toString() : str;
    }

    public static String a(String str, int i) {
        int iLastIndexOf;
        if (str.length() <= i) {
            return str;
        }
        if (str.charAt(i) == '/') {
            return str.substring(0, i);
        }
        HttpUrl httpUrlC = HttpUrl.c(str);
        if (httpUrlC == null) {
            return str.substring(0, i);
        }
        if (httpUrlC.f().lastIndexOf(47) >= 0 && (iLastIndexOf = str.lastIndexOf(47, i - 1)) >= 0) {
            return str.substring(0, iLastIndexOf);
        }
        return str.substring(0, i);
    }

    public static boolean a(Context context) {
        Boolean bool = f10447a;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getBoolean("firebase_performance_logcat_enabled", false));
            f10447a = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (PackageManager.NameNotFoundException | NullPointerException e) {
            com.google.firebase.perf.c.a.a().a("No perf logcat meta data found " + e.getMessage());
            return false;
        }
    }

    public static void a(boolean z, String str) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }
}
