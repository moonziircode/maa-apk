package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f7872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7873b;

    gg(hc hcVar, long j) {
        this.f7873b = hcVar;
        this.f7872a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7873b.s.m().f.a(this.f7872a);
        this.f7873b.s.y_().J_().a("Session timeout duration set", Long.valueOf(this.f7872a));
    }
}
