package com.google.firebase.crashlytics.a.c;

import java.lang.Thread;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
class n implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f9733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.a.i.e f9734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f9735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f9736d = new AtomicBoolean(false);

    interface a {
        void a(com.google.firebase.crashlytics.a.i.e eVar, Thread thread, Throwable th);
    }

    public n(a aVar, com.google.firebase.crashlytics.a.i.e eVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f9733a = aVar;
        this.f9734b = eVar;
        this.f9735c = uncaughtExceptionHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.google.firebase.crashlytics.a.c] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f9736d.set(true);
        ?? r1 = "Completed exception processing. Invoking default exception handler.";
        try {
            try {
                if (thread == 0) {
                    com.google.firebase.crashlytics.a.c.a().e("Could not handle uncaught exception; null thread");
                } else if (th == null) {
                    com.google.firebase.crashlytics.a.c.a().e("Could not handle uncaught exception; null throwable");
                } else {
                    this.f9733a.a(this.f9734b, thread, th);
                }
            } catch (Exception e) {
                com.google.firebase.crashlytics.a.c.a().e("An error occurred in the uncaught exception handler", e);
            }
            com.google.firebase.crashlytics.a.c.a().a("Completed exception processing. Invoking default exception handler.");
            r1 = this.f9735c;
            r1.uncaughtException(thread, th);
            thread = this.f9736d;
            thread.set(false);
        } catch (Throwable th2) {
            com.google.firebase.crashlytics.a.c.a().a(r1);
            this.f9735c.uncaughtException(thread, th);
            this.f9736d.set(false);
            throw th2;
        }
    }

    boolean a() {
        return this.f9736d.get();
    }
}
