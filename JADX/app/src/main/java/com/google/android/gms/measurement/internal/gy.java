package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f7919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f7921c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f7922d;
    final /* synthetic */ hc e;

    gy(hc hcVar, h hVar, int i, long j, boolean z) {
        this.e = hcVar;
        this.f7919a = hVar;
        this.f7920b = i;
        this.f7921c = j;
        this.f7922d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a(this.f7919a);
        hc.a(this.e, this.f7919a, this.f7920b, this.f7921c, false, this.f7922d);
    }
}
