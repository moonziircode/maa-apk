package com.google.firebase.crashlytics.a.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.karumi.dexter.BuildConfig;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class t implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f9756a = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f9757b = Pattern.quote("/");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v f9758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Context f9759d;
    private final String e;
    private final com.google.firebase.installations.d f;
    private final p g;
    private String h;

    public t(Context context, String str, com.google.firebase.installations.d dVar, p pVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f9759d = context;
        this.e = str;
        this.f = dVar;
        this.g = pVar;
        this.f9758c = new v();
    }

    private static String b(String str) {
        if (str == null) {
            return null;
        }
        return f9756a.matcher(str).replaceAll(BuildConfig.FLAVOR).toLowerCase(Locale.US);
    }

    @Override // com.google.firebase.crashlytics.a.c.u
    public synchronized String a() {
        String str = this.h;
        if (str != null) {
            return str;
        }
        com.google.firebase.crashlytics.a.c.a().b("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesA = g.a(this.f9759d);
        String string = sharedPreferencesA.getString("firebase.installation.id", null);
        com.google.firebase.crashlytics.a.c.a().b("Cached Firebase Installation ID: " + string);
        if (this.g.a()) {
            String strH = h();
            com.google.firebase.crashlytics.a.c.a().b("Fetched Firebase Installation ID: " + strH);
            if (strH == null) {
                strH = string == null ? b() : string;
            }
            if (strH.equals(string)) {
                this.h = a(sharedPreferencesA);
            } else {
                this.h = a(strH, sharedPreferencesA);
            }
        } else if (a(string)) {
            this.h = a(sharedPreferencesA);
        } else {
            this.h = a(b(), sharedPreferencesA);
        }
        if (this.h == null) {
            com.google.firebase.crashlytics.a.c.a().d("Unable to determine Crashlytics Install Id, creating a new one.");
            this.h = a(b(), sharedPreferencesA);
        }
        com.google.firebase.crashlytics.a.c.a().b("Crashlytics installation ID: " + this.h);
        return this.h;
    }

    static String b() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    static boolean a(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String a(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String h() {
        try {
            return (String) ad.a(this.f.e());
        } catch (Exception e) {
            com.google.firebase.crashlytics.a.c.a().d("Failed to retrieve Firebase Installations ID.", e);
            return null;
        }
    }

    private synchronized String a(String str, SharedPreferences sharedPreferences) {
        String strB;
        strB = b(UUID.randomUUID().toString());
        com.google.firebase.crashlytics.a.c.a().b("Created new Crashlytics installation ID: " + strB + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strB).putString("firebase.installation.id", str).apply();
        return strB;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return c(Build.VERSION.RELEASE);
    }

    public String e() {
        return c(Build.VERSION.INCREMENTAL);
    }

    public String f() {
        return String.format(Locale.US, "%s/%s", c(Build.MANUFACTURER), c(Build.MODEL));
    }

    private String c(String str) {
        return str.replaceAll(f9757b, BuildConfig.FLAVOR);
    }

    public String g() {
        return this.f9758c.a(this.f9759d);
    }
}
