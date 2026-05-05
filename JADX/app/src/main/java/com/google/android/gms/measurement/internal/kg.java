package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class kg implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f8130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f8132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f8133d;

    kg(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bi biVar, String str, String str2) {
        this.f8133d = appMeasurementDynamiteService;
        this.f8130a = biVar;
        this.f8131b = str;
        this.f8132c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f8133d.f7583a.s().a(this.f8130a, this.f8131b, this.f8132c);
    }
}
