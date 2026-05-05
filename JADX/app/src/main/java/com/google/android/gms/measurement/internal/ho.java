package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ho implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f7961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hr f7962b;

    ho(hr hrVar, long j) {
        this.f7962b = hrVar;
        this.f7961a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7962b.s.d().a(this.f7961a);
        this.f7962b.f7967a = null;
    }
}
