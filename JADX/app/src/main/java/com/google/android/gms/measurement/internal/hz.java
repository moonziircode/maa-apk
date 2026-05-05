package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class hz implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Bundle f7992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ir f7993c;

    hz(ir irVar, kk kkVar, Bundle bundle) {
        this.f7993c = irVar;
        this.f7991a = kkVar;
        this.f7992b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f7993c.f8044b;
        if (ddVar == null) {
            this.f7993c.s.y_().K_().a("Failed to send default event parameters to service");
            return;
        }
        try {
            com.google.android.gms.common.internal.q.a(this.f7991a);
            ddVar.a(this.f7992b, this.f7991a);
        } catch (RemoteException e) {
            this.f7993c.s.y_().K_().a("Failed to send default event parameters to service", e);
        }
    }
}
