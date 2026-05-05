package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f5238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f5239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f5240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f5241d;

    public static boolean a(Context context) {
        return a(context.getPackageManager());
    }

    public static boolean a(PackageManager packageManager) {
        if (f5238a == null) {
            f5238a = Boolean.valueOf(m.e() && packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f5238a.booleanValue();
    }

    public static boolean b(Context context) {
        if (!a(context)) {
            return false;
        }
        if (m.g()) {
            return e(context) && !m.h();
        }
        return true;
    }

    private static boolean e(Context context) {
        if (f5239b == null) {
            f5239b = Boolean.valueOf(m.f() && context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f5239b.booleanValue();
    }

    public static boolean c(Context context) {
        if (f5240c == null) {
            f5240c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.type.iot") || context.getPackageManager().hasSystemFeature("android.hardware.type.embedded"));
        }
        return f5240c.booleanValue();
    }

    public static boolean d(Context context) {
        return b(context.getPackageManager());
    }

    public static boolean b(PackageManager packageManager) {
        if (f5241d == null) {
            f5241d = Boolean.valueOf(m.h() && packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        return f5241d.booleanValue();
    }

    public static boolean a() {
        return "user".equals(Build.TYPE);
    }
}
