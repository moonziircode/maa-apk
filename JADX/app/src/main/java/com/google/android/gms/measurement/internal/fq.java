package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fq implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f7844d;
    final /* synthetic */ fr e;

    fq(fr frVar, String str, String str2, String str3, long j) {
        this.e = frVar;
        this.f7841a = str;
        this.f7842b = str2;
        this.f7843c = str3;
        this.f7844d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f7841a;
        if (str == null) {
            this.e.f7845a.m().r().a(this.f7842b, (hk) null);
        } else {
            this.e.f7845a.m().r().a(this.f7842b, new hk(this.f7843c, str, this.f7844d));
        }
    }
}
