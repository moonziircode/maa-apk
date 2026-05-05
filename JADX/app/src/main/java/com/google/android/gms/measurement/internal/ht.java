package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ht implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f7975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f7976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ jz f7977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ ir f7978d;

    ht(ir irVar, kk kkVar, boolean z, jz jzVar) {
        this.f7978d = irVar;
        this.f7975a = kkVar;
        this.f7976b = z;
        this.f7977c = jzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.f7978d.f8044b;
        if (ddVar == null) {
            this.f7978d.s.y_().K_().a("Discarding data. Failed to set user property");
            return;
        }
        com.google.android.gms.common.internal.q.a(this.f7975a);
        this.f7978d.a(ddVar, this.f7976b ? null : this.f7977c, this.f7975a);
        this.f7978d.u();
    }
}
