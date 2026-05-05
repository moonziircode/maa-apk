package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class bc implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f7618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ cd f7619b;

    bc(cd cdVar, long j) {
        this.f7619b = cdVar;
        this.f7618a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7619b.b(this.f7618a);
    }
}
