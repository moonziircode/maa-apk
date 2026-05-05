package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class fj implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ fr f7824b;

    fj(fr frVar, kk kkVar) {
        this.f7824b = frVar;
        this.f7823a = kkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7824b.f7845a.s();
        jw jwVar = this.f7824b.f7845a;
        kk kkVar = this.f7823a;
        jwVar.z_().u_();
        jwVar.t();
        com.google.android.gms.common.internal.q.a(kkVar.f8140a);
        h hVarA = h.a(kkVar.v);
        h hVarA2 = jwVar.a(kkVar.f8140a);
        jwVar.y_().h().a("Setting consent, package, consent", kkVar.f8140a, hVarA);
        jwVar.a(kkVar.f8140a, hVarA);
        if (hVarA.c(hVarA2)) {
            jwVar.d(kkVar);
        }
    }
}
