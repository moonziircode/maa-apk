package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fi implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7822b;

    fi(fr frVar, kk kkVar) {
        this.f7822b = frVar;
        this.f7821a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7822b.f7845a.s();
        jw jwVar = this.f7822b.f7845a;
        kk kkVar = this.f7821a;
        jwVar.z_().u_();
        jwVar.t();
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        jwVar.a(kkVar);
    }
}
