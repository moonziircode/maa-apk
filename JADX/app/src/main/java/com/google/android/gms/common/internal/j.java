package com.google.android.gms.common.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f5181a = 15;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f5182b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f5183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f5184d;

    public j(String str, String str2) {
        q.a(str, (Object) "log tag cannot be null");
        q.a(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f5183c = str;
        if (str2 == null || str2.length() <= 0) {
            this.f5184d = null;
        } else {
            this.f5184d = str2;
        }
    }

    public final boolean a(int i) {
        return Log.isLoggable(this.f5183c, i);
    }

    public final void a(String str, String str2) {
        if (a(3)) {
            Log.d(str, a(str2));
        }
    }

    public final void b(String str, String str2) {
        if (a(2)) {
            Log.v(str, a(str2));
        }
    }

    public final void c(String str, String str2) {
        if (a(5)) {
            Log.w(str, a(str2));
        }
    }

    public final void d(String str, String str2) {
        if (a(6)) {
            Log.e(str, a(str2));
        }
    }

    public final void a(String str, String str2, Throwable th) {
        if (a(6)) {
            Log.e(str, a(str2), th);
        }
    }

    private final String a(String str) {
        String str2 = this.f5184d;
        return str2 == null ? str : str2.concat(str);
    }
}
