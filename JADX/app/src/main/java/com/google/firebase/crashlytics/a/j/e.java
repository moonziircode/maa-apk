package com.google.firebase.crashlytics.a.j;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f10068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StackTraceElement[] f10069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f10070d;

    public e(Throwable th, d dVar) {
        this.f10067a = th.getLocalizedMessage();
        this.f10068b = th.getClass().getName();
        this.f10069c = dVar.a(th.getStackTrace());
        Throwable cause = th.getCause();
        this.f10070d = cause != null ? new e(cause, dVar) : null;
    }
}
