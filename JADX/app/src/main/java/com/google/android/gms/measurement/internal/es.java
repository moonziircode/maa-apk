package com.google.android.gms.measurement.internal;

import java.lang.Thread;

/* JADX INFO: loaded from: classes.dex */
final class es implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ev f7770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7771b;

    public es(ev evVar, String str) {
        this.f7770a = evVar;
        com.google.android.gms.common.internal.q.a(str);
        this.f7771b = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f7770a.s.y_().K_().a(this.f7771b, th);
    }
}
