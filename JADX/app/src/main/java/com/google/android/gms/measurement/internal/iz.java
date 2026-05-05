package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class iz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f8063a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jg f8064b;

    iz(jg jgVar, long j) {
        this.f8064b = jgVar;
        this.f8063a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jg.a(this.f8064b, this.f8063a);
    }
}
