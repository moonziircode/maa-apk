package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class hy implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hk f7989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ ir f7990b;

    hy(ir irVar, hk hkVar) {
        this.f7990b = irVar;
        this.f7989a = hkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f7990b.f8044b;
        if (ddVar == null) {
            this.f7990b.s.y_().K_().a("Failed to send current screen to service");
            return;
        }
        try {
            hk hkVar = this.f7989a;
            if (hkVar == null) {
                ddVar.a(0L, (String) null, (String) null, this.f7990b.s.O_().getPackageName());
            } else {
                ddVar.a(hkVar.f7950c, hkVar.f7948a, hkVar.f7949b, this.f7990b.s.O_().getPackageName());
            }
            this.f7990b.u();
        } catch (RemoteException e) {
            this.f7990b.s.y_().K_().a("Failed to send current screen to the service", e);
        }
    }
}
