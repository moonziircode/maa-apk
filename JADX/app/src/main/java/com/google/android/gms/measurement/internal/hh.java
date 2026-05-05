package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class hh implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f7944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f7945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f7946c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f7947d;

    hh(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bi biVar, u uVar, String str) {
        this.f7947d = appMeasurementDynamiteService;
        this.f7944a = biVar;
        this.f7945b = uVar;
        this.f7946c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7947d.f7583a.s().a(this.f7944a, this.f7945b, this.f7946c);
    }
}
