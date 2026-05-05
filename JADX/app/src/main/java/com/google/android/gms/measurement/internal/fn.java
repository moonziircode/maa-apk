package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fn implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jz f7834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kk f7835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fr f7836c;

    fn(fr frVar, jz jzVar, kk kkVar) {
        this.f7836c = frVar;
        this.f7834a = jzVar;
        this.f7835b = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7836c.f7845a.s();
        if (this.f7834a.a() == null) {
            this.f7836c.f7845a.a(this.f7834a, this.f7835b);
        } else {
            this.f7836c.f7845a.b(this.f7834a, this.f7835b);
        }
    }
}
