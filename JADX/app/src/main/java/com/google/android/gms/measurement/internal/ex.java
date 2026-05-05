package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ex implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ gb f7785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ey f7786b;

    ex(ey eyVar, gb gbVar) {
        this.f7786b = eyVar;
        this.f7785a = gbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ey.a(this.f7786b, this.f7785a);
        this.f7786b.a(this.f7785a.g);
    }
}
