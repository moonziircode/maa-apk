package com.google.android.gms.d;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5306c = 0;

    public v(Context context) {
        this.f5304a = context;
    }

    public final synchronized int a() {
        int i = this.f5306c;
        if (i != 0) {
            return i;
        }
        PackageManager packageManager = this.f5304a.getPackageManager();
        if (com.google.android.gms.common.c.c.a(this.f5304a).a("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!com.google.android.gms.common.util.m.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f5306c = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f5306c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.m.h()) {
            this.f5306c = 2;
        } else {
            this.f5306c = 1;
        }
        return this.f5306c;
    }

    public final synchronized int b() {
        PackageInfo packageInfoA;
        if (this.f5305b == 0 && (packageInfoA = a("com.google.android.gms")) != null) {
            this.f5305b = packageInfoA.versionCode;
        }
        return this.f5305b;
    }

    private final PackageInfo a(String str) {
        try {
            return com.google.android.gms.common.c.c.a(this.f5304a).b(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 23);
            sb.append("Failed to find package ");
            sb.append(strValueOf);
            Log.w("Metadata", sb.toString());
            return null;
        }
    }
}
