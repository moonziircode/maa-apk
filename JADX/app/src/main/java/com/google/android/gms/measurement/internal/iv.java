package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class iv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jw f8058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Runnable f8059b;

    iv(ix ixVar, jw jwVar, Runnable runnable) {
        this.f8058a = jwVar;
        this.f8059b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8058a.s();
        this.f8058a.a(this.f8059b);
        this.f8058a.x();
    }
}
