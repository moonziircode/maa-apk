package com.google.mlkit.common.b;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f10835a = new com.google.android.gms.common.internal.j("CommonUtils", BuildConfig.FLAVOR);

    public static String a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            com.google.android.gms.common.internal.j jVar = f10835a;
            String strValueOf = String.valueOf(e);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 48);
            sb.append("Exception thrown when trying to get app version ");
            sb.append(strValueOf);
            jVar.d("CommonUtils", sb.toString());
            return BuildConfig.FLAVOR;
        }
    }

    public static String a(Locale locale) {
        if (com.google.android.gms.common.util.m.f()) {
            return locale.toLanguageTag();
        }
        StringBuilder sb = new StringBuilder(locale.getLanguage());
        if (!TextUtils.isEmpty(locale.getCountry())) {
            sb.append("-");
            sb.append(locale.getCountry());
        }
        if (!TextUtils.isEmpty(locale.getVariant())) {
            sb.append("-");
            sb.append(locale.getVariant());
        }
        return sb.toString();
    }
}
