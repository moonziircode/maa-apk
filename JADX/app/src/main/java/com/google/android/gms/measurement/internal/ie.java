package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ie implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f8006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ir f8007b;

    ie(ir irVar, kk kkVar) {
        this.f8007b = irVar;
        this.f8006a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f8007b.f8044b;
        if (ddVar == null) {
            this.f8007b.s.y_().K_().a("Failed to send consent settings to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.q.a(this.f8006a);
            ddVar.d(this.f8006a);
            this.f8007b.u();
        } catch (RemoteException e) {
            this.f8007b.s.y_().K_().a("Failed to send consent settings to the service", e);
        }
    }
}
