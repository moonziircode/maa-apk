package androidx.camera.a;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f1097a = 3;

    static void a(int i) {
        f1097a = i;
    }

    public static boolean a(String str) {
        return f1097a <= 3 || Log.isLoggable(e(str), 3);
    }

    public static boolean b(String str) {
        return f1097a <= 4 || Log.isLoggable(e(str), 4);
    }

    public static boolean c(String str) {
        return f1097a <= 5 || Log.isLoggable(e(str), 5);
    }

    public static boolean d(String str) {
        return f1097a <= 6 || Log.isLoggable(e(str), 6);
    }

    public static void a(String str, String str2) {
        a(str, str2, null);
    }

    public static void a(String str, String str2, Throwable th) {
        if (a(str)) {
            Log.d(e(str), str2, th);
        }
    }

    public static void b(String str, String str2) {
        b(str, str2, null);
    }

    public static void b(String str, String str2, Throwable th) {
        if (b(str)) {
            Log.i(e(str), str2, th);
        }
    }

    public static void c(String str, String str2) {
        c(str, str2, null);
    }

    public static void c(String str, String str2, Throwable th) {
        if (c(str)) {
            Log.w(e(str), str2, th);
        }
    }

    public static void d(String str, String str2) {
        d(str, str2, null);
    }

    public static void d(String str, String str2, Throwable th) {
        if (d(str)) {
            Log.e(e(str), str2, th);
        }
    }

    private static String e(String str) {
        return (23 >= str.length() || Build.VERSION.SDK_INT >= 24) ? str : str.substring(0, 23);
    }
}
