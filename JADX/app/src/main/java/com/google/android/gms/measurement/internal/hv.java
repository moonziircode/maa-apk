package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class hv implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AtomicReference f7981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ kk f7982b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ ir f7983c;

    hv(ir irVar, AtomicReference atomicReference, kk kkVar) {
        this.f7983c = irVar;
        this.f7981a = atomicReference;
        this.f7982b = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f7981a) {
            try {
                try {
                } catch (RemoteException e) {
                    this.f7983c.s.y_().K_().a("Failed to get app instance id", e);
                    atomicReference = this.f7981a;
                }
                if (!this.f7983c.s.m().N_().e()) {
                    this.f7983c.s.y_().j().a("Analytics storage consent denied; will not get app instance id");
                    this.f7983c.s.p().b((String) null);
                    this.f7983c.s.m().e.a(null);
                    this.f7981a.set(null);
                    return;
                }
                dd ddVar = this.f7983c.f8044b;
                if (ddVar == null) {
                    this.f7983c.s.y_().K_().a("Failed to get app instance id");
                    return;
                }
                com.google.android.gms.common.internal.q.a(this.f7982b);
                this.f7981a.set(ddVar.a(this.f7982b));
                String str = (String) this.f7981a.get();
                if (str != null) {
                    this.f7983c.s.p().b(str);
                    this.f7983c.s.m().e.a(str);
                }
                this.f7983c.u();
                atomicReference = this.f7981a;
                atomicReference.notify();
            } finally {
                this.f7981a.notify();
            }
        }
    }
}
