package com.google.firebase.perf.config;

import android.content.Context;
import android.content.SharedPreferences;
import com.karumi.dexter.BuildConfig;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10397a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static d f10398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile SharedPreferences f10399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f10400d;

    public d(ExecutorService executorService) {
        this.f10400d = executorService;
    }

    public static synchronized d a() {
        if (f10398b == null) {
            f10398b = new d(Executors.newSingleThreadExecutor());
        }
        return f10398b;
    }

    public synchronized void a(final Context context) {
        if (this.f10399c == null && context != null) {
            this.f10400d.execute(new Runnable() { // from class: com.google.firebase.perf.config.-$$Lambda$d$Uam-GvunlYXO3lVD_52YxPaufAU
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.b(context);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context) {
        if (this.f10399c != null || context == null) {
            return;
        }
        this.f10399c = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    public com.google.firebase.perf.e.d<Boolean> a(String str) {
        if (str == null) {
            f10397a.a("Key is null when getting boolean value on device cache.");
            return com.google.firebase.perf.e.d.a();
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return com.google.firebase.perf.e.d.a();
            }
        }
        if (!this.f10399c.contains(str)) {
            return com.google.firebase.perf.e.d.a();
        }
        try {
            return com.google.firebase.perf.e.d.a(Boolean.valueOf(this.f10399c.getBoolean(str, false)));
        } catch (ClassCastException e) {
            f10397a.a("Key %s from sharedPreferences has type other than long: %s", str, e.getMessage());
            return com.google.firebase.perf.e.d.a();
        }
    }

    public boolean a(String str, boolean z) {
        if (str == null) {
            f10397a.a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return false;
            }
        }
        this.f10399c.edit().putBoolean(str, z).apply();
        return true;
    }

    public com.google.firebase.perf.e.d<String> b(String str) {
        if (str == null) {
            f10397a.a("Key is null when getting String value on device cache.");
            return com.google.firebase.perf.e.d.a();
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return com.google.firebase.perf.e.d.a();
            }
        }
        if (!this.f10399c.contains(str)) {
            return com.google.firebase.perf.e.d.a();
        }
        try {
            return com.google.firebase.perf.e.d.a(this.f10399c.getString(str, BuildConfig.FLAVOR));
        } catch (ClassCastException e) {
            f10397a.a("Key %s from sharedPreferences has type other than String: %s", str, e.getMessage());
            return com.google.firebase.perf.e.d.a();
        }
    }

    public boolean a(String str, String str2) {
        if (str == null) {
            f10397a.a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.f10399c.edit().remove(str).apply();
            return true;
        }
        this.f10399c.edit().putString(str, str2).apply();
        return true;
    }

    public com.google.firebase.perf.e.d<Float> c(String str) {
        if (str == null) {
            f10397a.a("Key is null when getting float value on device cache.");
            return com.google.firebase.perf.e.d.a();
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return com.google.firebase.perf.e.d.a();
            }
        }
        if (!this.f10399c.contains(str)) {
            return com.google.firebase.perf.e.d.a();
        }
        try {
            return com.google.firebase.perf.e.d.a(Float.valueOf(this.f10399c.getFloat(str, 0.0f)));
        } catch (ClassCastException e) {
            f10397a.a("Key %s from sharedPreferences has type other than float: %s", str, e.getMessage());
            return com.google.firebase.perf.e.d.a();
        }
    }

    public boolean a(String str, float f) {
        if (str == null) {
            f10397a.a("Key is null when setting float value on device cache.");
            return false;
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return false;
            }
        }
        this.f10399c.edit().putFloat(str, f).apply();
        return true;
    }

    public com.google.firebase.perf.e.d<Long> d(String str) {
        if (str == null) {
            f10397a.a("Key is null when getting long value on device cache.");
            return com.google.firebase.perf.e.d.a();
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return com.google.firebase.perf.e.d.a();
            }
        }
        if (!this.f10399c.contains(str)) {
            return com.google.firebase.perf.e.d.a();
        }
        try {
            return com.google.firebase.perf.e.d.a(Long.valueOf(this.f10399c.getLong(str, 0L)));
        } catch (ClassCastException e) {
            f10397a.a("Key %s from sharedPreferences has type other than long: %s", str, e.getMessage());
            return com.google.firebase.perf.e.d.a();
        }
    }

    public boolean a(String str, long j) {
        if (str == null) {
            f10397a.a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.f10399c == null) {
            a(b());
            if (this.f10399c == null) {
                return false;
            }
        }
        this.f10399c.edit().putLong(str, j).apply();
        return true;
    }

    private Context b() {
        try {
            com.google.firebase.b.d();
            return com.google.firebase.b.d().a();
        } catch (IllegalStateException unused) {
            return null;
        }
    }
}
