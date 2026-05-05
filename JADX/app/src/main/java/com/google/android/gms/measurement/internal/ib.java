package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class ib implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ u f7999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8000b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f8001c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ir f8002d;

    ib(ir irVar, u uVar, String str, com.google.android.gms.f.j.bi biVar) {
        this.f8002d = irVar;
        this.f7999a = uVar;
        this.f8000b = str;
        this.f8001c = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ey eyVar;
        byte[] bArrA = null;
        try {
            try {
                dd ddVar = this.f8002d.f8044b;
                if (ddVar == null) {
                    this.f8002d.s.y_().K_().a("Discarding data. Failed to send event to service to bundle");
                    eyVar = this.f8002d.s;
                } else {
                    bArrA = ddVar.a(this.f7999a, this.f8000b);
                    this.f8002d.u();
                    eyVar = this.f8002d.s;
                }
            } catch (RemoteException e) {
                this.f8002d.s.y_().K_().a("Failed to send event to the service to bundle", e);
                eyVar = this.f8002d.s;
            }
            eyVar.u().a(this.f8001c, bArrA);
        } catch (Throwable th) {
            this.f8002d.s.u().a(this.f8001c, bArrA);
            throw th;
        }
    }
}
