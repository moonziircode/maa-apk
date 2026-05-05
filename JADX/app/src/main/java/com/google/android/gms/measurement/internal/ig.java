package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ig implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f8012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f8013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ c f8014c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ c f8015d;
    final /* synthetic */ ir e;

    ig(ir irVar, boolean z, kk kkVar, boolean z2, c cVar, c cVar2) {
        this.e = irVar;
        this.f8012a = kkVar;
        this.f8013b = z2;
        this.f8014c = cVar;
        this.f8015d = cVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.e.f8044b;
        if (ddVar == null) {
            this.e.s.y_().K_().a("Discarding data. Failed to send conditional user property to service");
            return;
        }
        com.google.android.gms.common.internal.q.a(this.f8012a);
        this.e.a(ddVar, this.f8013b ? null : this.f8014c, this.f8012a);
        this.e.u();
    }
}
