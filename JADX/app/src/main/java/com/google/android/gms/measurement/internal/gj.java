package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7881b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f7882c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ long f7883d;
    final /* synthetic */ hc e;

    gj(hc hcVar, String str, String str2, Object obj, long j) {
        this.e = hcVar;
        this.f7880a = str;
        this.f7881b = str2;
        this.f7882c = obj;
        this.f7883d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.a(this.f7880a, this.f7881b, this.f7882c, this.f7883d);
    }
}
