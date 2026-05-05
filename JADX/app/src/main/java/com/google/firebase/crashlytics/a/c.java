package com.google.firebase.crashlytics.a;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final c f9641a = new c("FirebaseCrashlytics");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9643c = 4;

    public c(String str) {
        this.f9642b = str;
    }

    public static c a() {
        return f9641a;
    }

    private boolean a(int i) {
        return this.f9643c <= i || Log.isLoggable(this.f9642b, i);
    }

    public void a(String str, Throwable th) {
        if (a(3)) {
            Log.d(this.f9642b, str, th);
        }
    }

    public void b(String str, Throwable th) {
        if (a(2)) {
            Log.v(this.f9642b, str, th);
        }
    }

    public void c(String str, Throwable th) {
        if (a(4)) {
            Log.i(this.f9642b, str, th);
        }
    }

    public void d(String str, Throwable th) {
        if (a(5)) {
            Log.w(this.f9642b, str, th);
        }
    }

    public void e(String str, Throwable th) {
        if (a(6)) {
            Log.e(this.f9642b, str, th);
        }
    }

    public void a(String str) {
        a(str, null);
    }

    public void b(String str) {
        b(str, null);
    }

    public void c(String str) {
        c(str, null);
    }

    public void d(String str) {
        d(str, null);
    }

    public void e(String str) {
        e(str, null);
    }
}
