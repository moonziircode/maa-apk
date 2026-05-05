package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class iy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f8061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jg f8062b;

    iy(jg jgVar, long j) {
        this.f8062b = jgVar;
        this.f8061a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jg.b(this.f8062b, this.f8061a);
    }
}
