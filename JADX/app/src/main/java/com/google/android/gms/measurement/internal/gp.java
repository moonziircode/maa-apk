package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class gp implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f7899d;
    final /* synthetic */ hc e;

    gp(hc hcVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.e = hcVar;
        this.f7896a = atomicReference;
        this.f7897b = str2;
        this.f7898c = str3;
        this.f7899d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.s.s().a(this.f7896a, null, this.f7897b, this.f7898c, this.f7899d);
    }
}
