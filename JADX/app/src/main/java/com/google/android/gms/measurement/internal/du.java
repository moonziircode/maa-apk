package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class du implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ boolean f7716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ dv f7717b;

    du(dv dvVar, boolean z) {
        this.f7717b = dvVar;
        this.f7716a = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7717b.f7719b.a(this.f7716a);
    }
}
