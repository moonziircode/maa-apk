package com.google.android.gms.common.util;

import android.content.Context;
import android.os.DropBoxManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f5233a = {"android.", "com.android.", "dalvik.", "java.", "javax."};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static DropBoxManager f5234b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f5235c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f5236d = -1;
    private static int e = 0;
    private static int f = 0;

    public static boolean a(Context context, Throwable th) {
        return a(context, th, 536870912);
    }

    private static boolean a(Context context, Throwable th, int i) {
        try {
            com.google.android.gms.common.internal.q.a(context);
            com.google.android.gms.common.internal.q.a(th);
            return false;
        } catch (Exception e2) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e2);
            return false;
        }
    }
}
