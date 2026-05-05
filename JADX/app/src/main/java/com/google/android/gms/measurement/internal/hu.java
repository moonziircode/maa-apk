package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class hu implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ir f7980b;

    hu(ir irVar, kk kkVar) {
        this.f7980b = irVar;
        this.f7979a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f7980b.f8044b;
        if (ddVar == null) {
            this.f7980b.s.y_().K_().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.q.a(this.f7979a);
            ddVar.c(this.f7979a);
        } catch (RemoteException e) {
            this.f7980b.s.y_().K_().a("Failed to reset data on the service: remote exception", e);
        }
        this.f7980b.u();
    }
}
