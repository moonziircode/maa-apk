package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fb implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c f7797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7798b;

    fb(fr frVar, c cVar) {
        this.f7798b = frVar;
        this.f7797a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7798b.f7845a.s();
        if (this.f7797a.f7645c.a() == null) {
            this.f7798b.f7845a.a(this.f7797a);
        } else {
            this.f7798b.f7845a.b(this.f7797a);
        }
    }
}
