package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f7884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ hc f7885b;

    gk(hc hcVar, long j) {
        this.f7885b = hcVar;
        this.f7884a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7885b.a(this.f7884a, true);
        this.f7885b.s.s().a(new AtomicReference<>());
    }
}
