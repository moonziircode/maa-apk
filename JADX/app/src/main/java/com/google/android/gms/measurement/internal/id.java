package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class id implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f8004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ir f8005b;

    id(ir irVar, kk kkVar) {
        this.f8005b = irVar;
        this.f8004a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f8005b.f8044b;
        if (ddVar == null) {
            this.f8005b.s.y_().K_().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.q.a(this.f8004a);
            ddVar.e(this.f8004a);
            this.f8005b.u();
        } catch (RemoteException e) {
            this.f8005b.s.y_().K_().a("Failed to send measurementEnabled to the service", e);
        }
    }
}
