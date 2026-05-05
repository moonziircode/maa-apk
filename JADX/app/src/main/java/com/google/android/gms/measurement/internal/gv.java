package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Boolean f7909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7910b;

    gv(hc hcVar, Boolean bool) {
        this.f7910b = hcVar;
        this.f7909a = bool;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7910b.a(this.f7909a, true);
    }
}
