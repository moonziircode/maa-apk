package com.google.android.gms.common;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.internal.an;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f5100b = j.f5208b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f5099a = new f();

    public static f b() {
        return f5099a;
    }

    f() {
    }

    public int a(Context context) {
        return b(context, f5100b);
    }

    public int b(Context context, int i) {
        int iB = j.b(context, i);
        if (j.c(context, iB)) {
            return 18;
        }
        return iB;
    }

    public boolean a(int i) {
        return j.b(i);
    }

    public Intent a(Context context, int i, String str) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            return an.a("com.google.android.gms");
        }
        if (context != null && com.google.android.gms.common.util.j.b(context)) {
            return an.a();
        }
        return an.a("com.google.android.gms", b(context, str));
    }

    public PendingIntent a(Context context, int i, int i2) {
        return a(context, i, i2, null);
    }

    public PendingIntent a(Context context, int i, int i2, String str) {
        Intent intentA = a(context, i, str);
        if (intentA == null) {
            return null;
        }
        return PendingIntent.getActivity(context, i2, intentA, 134217728);
    }

    public int c(Context context) {
        return j.f(context);
    }

    public boolean a(Context context, String str) {
        return j.a(context, str);
    }

    public String b(int i) {
        return j.a(i);
    }

    private static String b(Context context, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("gcore_");
        sb.append(f5100b);
        sb.append("-");
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        sb.append("-");
        if (context != null) {
            sb.append(context.getPackageName());
        }
        sb.append("-");
        if (context != null) {
            try {
                sb.append(com.google.android.gms.common.c.c.a(context).b(context.getPackageName(), 0).versionCode);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return sb.toString();
    }
}
