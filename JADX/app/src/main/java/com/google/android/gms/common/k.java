package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static k f5211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f5212b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile String f5213c;

    private k(Context context) {
        this.f5212b = context.getApplicationContext();
    }

    public static k a(Context context) {
        com.google.android.gms.common.internal.q.a(context);
        synchronized (k.class) {
            if (f5211a == null) {
                q.a(context);
                f5211a = new k(context);
            }
        }
        return f5211a;
    }

    public boolean a(int i) {
        z zVarA;
        String[] packagesForUid = this.f5212b.getPackageManager().getPackagesForUid(i);
        if (packagesForUid == null || packagesForUid.length == 0) {
            zVarA = z.a("no pkgs");
        } else {
            zVarA = null;
            int length = packagesForUid.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    zVarA = a(packagesForUid[i2], false, false);
                    if (zVarA.f5259a) {
                        break;
                    }
                    i2++;
                } else {
                    zVarA = (z) com.google.android.gms.common.internal.q.a(zVarA);
                    break;
                }
            }
        }
        zVarA.c();
        return zVarA.f5259a;
    }

    public static boolean a(PackageInfo packageInfo, boolean z) {
        if (packageInfo != null && packageInfo.signatures != null) {
            if ((z ? a(packageInfo, w.f5253a) : a(packageInfo, w.f5253a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean a(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (a(packageInfo, false)) {
            return true;
        }
        if (a(packageInfo, true)) {
            if (j.c(this.f5212b)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }

    private final z a(String str, boolean z, boolean z2) {
        z zVarA;
        if (str == null) {
            return z.a("null pkg");
        }
        if (str.equals(this.f5213c)) {
            return z.a();
        }
        try {
            PackageInfo packageInfo = this.f5212b.getPackageManager().getPackageInfo(str, 64);
            boolean zC = j.c(this.f5212b);
            if (packageInfo == null) {
                zVarA = z.a("null pkg");
            } else if (packageInfo.signatures == null || packageInfo.signatures.length != 1) {
                zVarA = z.a("single cert required");
            } else {
                u uVar = new u(packageInfo.signatures[0].toByteArray());
                String str2 = packageInfo.packageName;
                z zVarA2 = q.a(str2, uVar, zC, false);
                zVarA = (!zVarA2.f5259a || packageInfo.applicationInfo == null || (packageInfo.applicationInfo.flags & 2) == 0 || !q.a(str2, uVar, false, true).f5259a) ? zVarA2 : z.a("debuggable release cert app rejected");
            }
            if (zVarA.f5259a) {
                this.f5213c = str;
            }
            return zVarA;
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(str);
            return z.a(strValueOf.length() != 0 ? "no pkg ".concat(strValueOf) : new String("no pkg "), e);
        }
    }

    private static r a(PackageInfo packageInfo, r... rVarArr) {
        if (packageInfo.signatures == null) {
            return null;
        }
        if (packageInfo.signatures.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        u uVar = new u(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < rVarArr.length; i++) {
            if (rVarArr[i].equals(uVar)) {
                return rVarArr[i];
            }
        }
        return null;
    }
}
