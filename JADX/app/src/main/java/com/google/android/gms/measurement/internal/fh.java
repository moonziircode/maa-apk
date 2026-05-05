package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7820b;

    fh(fr frVar, kk kkVar) {
        this.f7820b = frVar;
        this.f7819a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7820b.f7845a.s();
        this.f7820b.f7845a.d(this.f7819a);
    }
}
