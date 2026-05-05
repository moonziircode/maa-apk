package com.google.android.gms.common.internal;

import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.b.a;
import com.google.android.gms.common.l;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.b.g<String, String> f5197a = new androidx.b.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Locale f5198b;

    public static String a(Context context, int i) {
        Resources resources = context.getResources();
        switch (i) {
            case 1:
                return resources.getString(a.b.f);
            case 2:
                return resources.getString(a.b.l);
            case 3:
                return resources.getString(a.b.f4908c);
            case 4:
            case 6:
            case 18:
                return null;
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return a(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return a(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                StringBuilder sb = new StringBuilder(33);
                sb.append("Unexpected error code ");
                sb.append(i);
                Log.e("GoogleApiAvailability", sb.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return a(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return a(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String b(Context context, int i) {
        String strA;
        if (i == 6) {
            strA = a(context, "common_google_play_services_resolution_required_title");
        } else {
            strA = a(context, i);
        }
        return strA == null ? context.getResources().getString(a.b.h) : strA;
    }

    public static String c(Context context, int i) {
        Resources resources = context.getResources();
        String strB = b(context);
        if (i == 1) {
            return resources.getString(a.b.e, strB);
        }
        if (i == 2) {
            return com.google.android.gms.common.util.j.b(context) ? resources.getString(a.b.n) : resources.getString(a.b.k, strB);
        }
        if (i == 3) {
            return resources.getString(a.b.f4907b, strB);
        }
        if (i == 5) {
            return a(context, "common_google_play_services_invalid_account_text", strB);
        }
        if (i == 7) {
            return a(context, "common_google_play_services_network_error_text", strB);
        }
        if (i == 9) {
            return resources.getString(a.b.i, strB);
        }
        if (i != 20) {
            switch (i) {
                case 16:
                    return a(context, "common_google_play_services_api_unavailable_text", strB);
                case 17:
                    return a(context, "common_google_play_services_sign_in_failed_text", strB);
                case 18:
                    return resources.getString(a.b.m, strB);
                default:
                    return resources.getString(l.a.f5214a, strB);
            }
        }
        return a(context, "common_google_play_services_restricted_profile_text", strB);
    }

    public static String d(Context context, int i) {
        if (i == 6 || i == 19) {
            return a(context, "common_google_play_services_resolution_required_text", b(context));
        }
        return c(context, i);
    }

    public static String e(Context context, int i) {
        Resources resources = context.getResources();
        if (i == 1) {
            return resources.getString(a.b.f4909d);
        }
        if (i == 2) {
            return resources.getString(a.b.j);
        }
        if (i == 3) {
            return resources.getString(a.b.f4906a);
        }
        return resources.getString(R.string.ok);
    }

    private static String b(Context context) {
        String packageName = context.getPackageName();
        try {
            return com.google.android.gms.common.c.c.a(context).b(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    private static String a(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strA = a(context, str);
        if (strA == null) {
            strA = resources.getString(l.a.f5214a);
        }
        return String.format(resources.getConfiguration().locale, strA, str2);
    }

    private static String a(Context context, String str) {
        androidx.b.g<String, String> gVar = f5197a;
        synchronized (gVar) {
            Locale localeA = androidx.core.c.c.a(context.getResources().getConfiguration()).a(0);
            if (!localeA.equals(f5198b)) {
                gVar.clear();
                f5198b = localeA;
            }
            String str2 = gVar.get(str);
            if (str2 != null) {
                return str2;
            }
            Resources resourcesA = com.google.android.gms.common.i.a(context);
            if (resourcesA == null) {
                return null;
            }
            int identifier = resourcesA.getIdentifier(str, "string", "com.google.android.gms");
            if (identifier == 0) {
                String strValueOf = String.valueOf(str);
                Log.w("GoogleApiAvailability", strValueOf.length() != 0 ? "Missing resource: ".concat(strValueOf) : new String("Missing resource: "));
                return null;
            }
            String string = resourcesA.getString(identifier);
            if (TextUtils.isEmpty(string)) {
                String strValueOf2 = String.valueOf(str);
                Log.w("GoogleApiAvailability", strValueOf2.length() != 0 ? "Got empty resource: ".concat(strValueOf2) : new String("Got empty resource: "));
                return null;
            }
            gVar.put(str, string);
            return string;
        }
    }

    public static String a(Context context) {
        return context.getResources().getString(a.b.g);
    }
}
