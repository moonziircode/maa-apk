package com.google.firebase.crashlytics.a.c;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9647d;
    public final String e;
    public final String f;
    public final com.google.firebase.crashlytics.a.k.b g;

    public static a a(Context context, t tVar, String str, String str2, com.google.firebase.crashlytics.a.k.b bVar) throws PackageManager.NameNotFoundException {
        String packageName = context.getPackageName();
        String strG = tVar.g();
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
        return new a(str, str2, strG, packageName, Integer.toString(packageInfo.versionCode), packageInfo.versionName == null ? "0.0" : packageInfo.versionName, bVar);
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, com.google.firebase.crashlytics.a.k.b bVar) {
        this.f9644a = str;
        this.f9645b = str2;
        this.f9646c = str3;
        this.f9647d = str4;
        this.e = str5;
        this.f = str6;
        this.g = bVar;
    }
}
