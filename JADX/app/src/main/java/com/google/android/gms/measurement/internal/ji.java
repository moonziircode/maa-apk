package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ji implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ki f8084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8085b;

    ji(AppMeasurementDynamiteService appMeasurementDynamiteService, ki kiVar) {
        this.f8085b = appMeasurementDynamiteService;
        this.f8084a = kiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8085b.f7583a.p().a(this.f8084a);
    }
}
