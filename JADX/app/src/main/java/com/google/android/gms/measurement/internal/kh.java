package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class kh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f8134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8135b;

    kh(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bi biVar) {
        this.f8135b = appMeasurementDynamiteService;
        this.f8134a = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8135b.f7583a.u().a(this.f8134a, this.f8135b.f7583a.C());
    }
}
