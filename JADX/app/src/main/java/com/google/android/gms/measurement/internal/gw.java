package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ h f7911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f7912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f7913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f7914d;
    final /* synthetic */ boolean e;
    final /* synthetic */ hc f;

    gw(hc hcVar, h hVar, long j, int i, long j2, boolean z) {
        this.f = hcVar;
        this.f7911a = hVar;
        this.f7912b = j;
        this.f7913c = i;
        this.f7914d = j2;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f.a(this.f7911a);
        this.f.a(this.f7912b, false);
        hc.a(this.f, this.f7911a, this.f7913c, this.f7914d, true, this.e);
    }
}
