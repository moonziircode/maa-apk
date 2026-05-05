package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class gh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f7874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f7875b;

    gh(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bi biVar) {
        this.f7875b = appMeasurementDynamiteService;
        this.f7874a = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7875b.f7583a.s().a(this.f7874a);
    }
}
