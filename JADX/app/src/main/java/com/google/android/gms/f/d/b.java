package com.google.android.gms.f.d;

import android.content.Context;
import android.os.Build;
import android.os.UserManager;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile UserManager f5410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f5411b = !a();

    private b() {
    }

    private static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean a(Context context) {
        return a() && !b(context);
    }

    private static boolean b(Context context) {
        boolean zIsUserUnlocked = f5411b;
        if (!zIsUserUnlocked) {
            UserManager userManager = f5410a;
            if (userManager == null) {
                synchronized (b.class) {
                    userManager = f5410a;
                    if (userManager == null) {
                        UserManager userManager2 = (UserManager) context.getSystemService(UserManager.class);
                        f5410a = userManager2;
                        if (userManager2 == null) {
                            f5411b = true;
                            return true;
                        }
                        userManager = userManager2;
                    }
                }
            }
            zIsUserUnlocked = userManager.isUserUnlocked();
            f5411b = zIsUserUnlocked;
            if (zIsUserUnlocked) {
                f5410a = null;
            }
        }
        return zIsUserUnlocked;
    }
}
