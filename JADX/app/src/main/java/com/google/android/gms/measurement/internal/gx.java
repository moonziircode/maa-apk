package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gx implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f7915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f7916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f7917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f7918d;
    final /* synthetic */ hc e;

    gx(hc hcVar, h hVar, int i, long j, boolean z) {
        this.e = hcVar;
        this.f7915a = hVar;
        this.f7916b = i;
        this.f7917c = j;
        this.f7918d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a(this.f7915a);
        hc.a(this.e, this.f7915a, this.f7916b, this.f7917c, false, this.f7918d);
    }
}
