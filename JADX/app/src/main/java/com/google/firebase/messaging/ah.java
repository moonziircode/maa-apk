package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f10230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f10231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f10232d;
    private int e = 0;

    ah(Context context) {
        this.f10229a = context;
    }

    private PackageInfo a(String str) {
        try {
            return this.f10229a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(strValueOf);
            Log.w("FirebaseMessaging", sb.toString());
            return null;
        }
    }

    static String a(com.google.firebase.b bVar) {
        String strC = bVar.c().c();
        if (strC != null) {
            return strC;
        }
        String strB = bVar.c().b();
        if (!strB.startsWith("1:")) {
            return strB;
        }
        String[] strArrSplit = strB.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private synchronized void f() {
        PackageInfo packageInfoA = a(this.f10229a.getPackageName());
        if (packageInfoA != null) {
            this.f10230b = Integer.toString(packageInfoA.versionCode);
            this.f10231c = packageInfoA.versionName;
        }
    }

    boolean a() {
        return b() != 0;
    }

    synchronized int b() {
        int i = this.e;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.f10229a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i2 = 1;
        if (!com.google.android.gms.common.util.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.m.h()) {
            this.e = 2;
            i2 = 2;
        } else {
            this.e = 1;
        }
        return i2;
    }

    synchronized String c() {
        if (this.f10230b == null) {
            f();
        }
        return this.f10230b;
    }

    synchronized String d() {
        if (this.f10231c == null) {
            f();
        }
        return this.f10231c;
    }

    synchronized int e() {
        PackageInfo packageInfoA;
        if (this.f10232d == 0 && (packageInfoA = a("com.google.android.gms")) != null) {
            this.f10232d = packageInfoA.versionCode;
        }
        return this.f10232d;
    }
}
