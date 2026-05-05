package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class hx implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ir f7988b;

    hx(ir irVar, kk kkVar) {
        this.f7988b = irVar;
        this.f7987a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f7988b.f8044b;
        if (ddVar == null) {
            this.f7988b.s.y_().K_().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            com.google.android.gms.common.internal.q.a(this.f7987a);
            ddVar.b(this.f7987a);
            this.f7988b.s.i().f();
            this.f7988b.a(ddVar, (com.google.android.gms.common.internal.a.a) null, this.f7987a);
            this.f7988b.u();
        } catch (RemoteException e) {
            this.f7988b.s.y_().K_().a("Failed to send app launch to the service", e);
        }
    }
}
