package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes.dex */
final class im implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ComponentName f8034a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ iq f8035b;

    im(iq iqVar, ComponentName componentName) {
        this.f8035b = iqVar;
        this.f8034a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ir.a(this.f8035b.f8040a, this.f8034a);
    }
}
