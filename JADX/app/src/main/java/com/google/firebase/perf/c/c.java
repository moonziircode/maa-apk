package com.google.firebase.perf.c;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f10373a;

    public static synchronized c a() {
        if (f10373a == null) {
            f10373a = new c();
        }
        return f10373a;
    }

    void a(String str) {
        Log.d("FirebasePerformance", str);
    }

    void b(String str) {
        Log.i("FirebasePerformance", str);
    }

    void c(String str) {
        Log.w("FirebasePerformance", str);
    }

    void d(String str) {
        Log.e("FirebasePerformance", str);
    }

    private c() {
    }
}
