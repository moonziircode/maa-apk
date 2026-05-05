package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fl implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f7828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ fr f7830c;

    fl(fr frVar, u uVar, String str) {
        this.f7830c = frVar;
        this.f7828a = uVar;
        this.f7829b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7830c.f7845a.s();
        this.f7830c.f7845a.a(this.f7828a, this.f7829b);
    }
}
