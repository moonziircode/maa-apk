package com.esafirm.imagepicker.helper;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f4554a;

    public static void a(String str) {
        f4554a = str;
    }

    private static String a() {
        String str = f4554a;
        return (str == null || str.isEmpty()) ? Locale.getDefault().getLanguage() : f4554a;
    }

    public static Context a(Context context) {
        Locale localeA = a(new Locale(a()));
        Locale.setDefault(localeA);
        Resources resources = context.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(localeA);
            return context.createConfigurationContext(configuration);
        }
        configuration.locale = localeA;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }

    private static Locale a(Locale locale) {
        String strValueOf = String.valueOf(locale);
        if (strValueOf.length() == 5) {
            return new Locale(strValueOf.substring(0, 2), strValueOf.substring(3, 5).toUpperCase());
        }
        if (!strValueOf.equals("zh")) {
            return locale;
        }
        if (Locale.getDefault().getCountry().equals("TW")) {
            return new Locale("zh", "TW");
        }
        return new Locale("zh", "CN");
    }
}
