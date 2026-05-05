package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
final class Cif implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f8008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ boolean f8009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ u f8010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ String f8011d;
    final /* synthetic */ ir e;

    Cif(ir irVar, boolean z, kk kkVar, boolean z2, u uVar, String str) {
        this.e = irVar;
        this.f8008a = kkVar;
        this.f8009b = z2;
        this.f8010c = uVar;
        this.f8011d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dd ddVar = this.e.f8044b;
        if (ddVar == null) {
            this.e.s.y_().K_().a("Discarding data. Failed to send event to service");
            return;
        }
        com.google.android.gms.common.internal.q.a(this.f8008a);
        this.e.a(ddVar, this.f8009b ? null : this.f8010c, this.f8008a);
        this.e.u();
    }
}
