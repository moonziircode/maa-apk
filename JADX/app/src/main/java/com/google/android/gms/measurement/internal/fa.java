package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fa implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f7794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kk f7795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fr f7796c;

    fa(fr frVar, c cVar, kk kkVar) {
        this.f7796c = frVar;
        this.f7794a = cVar;
        this.f7795b = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7796c.f7845a.s();
        if (this.f7794a.f7645c.a() == null) {
            this.f7796c.f7845a.a(this.f7794a, this.f7795b);
        } else {
            this.f7796c.f7845a.b(this.f7794a, this.f7795b);
        }
    }
}
