package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class hp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hk f7963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f7964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ hr f7965c;

    hp(hr hrVar, hk hkVar, long j) {
        this.f7965c = hrVar;
        this.f7963a = hkVar;
        this.f7964b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7965c.a(this.f7963a, false, this.f7964b);
        hr hrVar = this.f7965c;
        hrVar.f7967a = null;
        hrVar.s.s().a((hk) null);
    }
}
