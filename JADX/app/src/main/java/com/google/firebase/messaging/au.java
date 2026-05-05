package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class au {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakReference<au> f10270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f10271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ap f10272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Executor f10273d;

    private au(SharedPreferences sharedPreferences, Executor executor) {
        this.f10273d = executor;
        this.f10271b = sharedPreferences;
    }

    public static synchronized au a(Context context, Executor executor) {
        WeakReference<au> weakReference = f10270a;
        au auVar = weakReference != null ? weakReference.get() : null;
        if (auVar != null) {
            return auVar;
        }
        au auVar2 = new au(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
        auVar2.b();
        f10270a = new WeakReference<>(auVar2);
        return auVar2;
    }

    private synchronized void b() {
        this.f10272c = ap.a(this.f10271b, "topic_operation_queue", ",", this.f10273d);
    }

    synchronized at a() {
        return at.b(this.f10272c.b());
    }

    synchronized boolean a(at atVar) {
        return this.f10272c.a(atVar.c());
    }

    synchronized boolean b(at atVar) {
        return this.f10272c.a((Object) atVar.c());
    }
}
