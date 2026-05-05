package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7840b;

    fp(fr frVar, kk kkVar) {
        this.f7840b = frVar;
        this.f7839a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7840b.f7845a.s();
        this.f7840b.f7845a.c(this.f7839a);
    }
}
