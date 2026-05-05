package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class go implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ hc f7895d;

    go(hc hcVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f7895d = hcVar;
        this.f7892a = atomicReference;
        this.f7893b = str2;
        this.f7894c = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7895d.s.s().a(this.f7892a, (String) null, this.f7893b, this.f7894c);
    }
}
