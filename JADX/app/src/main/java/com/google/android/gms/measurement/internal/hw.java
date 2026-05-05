package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class hw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f7985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ir f7986c;

    hw(ir irVar, kk kkVar, com.google.android.gms.f.j.bi biVar) {
        this.f7986c = irVar;
        this.f7984a = kkVar;
        this.f7985b = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ey eyVar;
        String strA = null;
        try {
            try {
                if (this.f7986c.s.m().N_().e()) {
                    dd ddVar = this.f7986c.f8044b;
                    if (ddVar == null) {
                        this.f7986c.s.y_().K_().a("Failed to get app instance id");
                        eyVar = this.f7986c.s;
                    } else {
                        com.google.android.gms.common.internal.q.a(this.f7984a);
                        strA = ddVar.a(this.f7984a);
                        if (strA != null) {
                            this.f7986c.s.p().b(strA);
                            this.f7986c.s.m().e.a(strA);
                        }
                        this.f7986c.u();
                        eyVar = this.f7986c.s;
                    }
                } else {
                    this.f7986c.s.y_().j().a("Analytics storage consent denied; will not get app instance id");
                    this.f7986c.s.p().b((String) null);
                    this.f7986c.s.m().e.a(null);
                    eyVar = this.f7986c.s;
                }
            } catch (RemoteException e) {
                this.f7986c.s.y_().K_().a("Failed to get app instance id", e);
                eyVar = this.f7986c.s;
            }
            eyVar.u().a(this.f7985b, strA);
        } catch (Throwable th) {
            this.f7986c.s.u().a(this.f7985b, (String) null);
            throw th;
        }
    }
}
