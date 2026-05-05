package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ih implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.f.j.bi f8016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f8017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f8018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f8019d;
    final /* synthetic */ AppMeasurementDynamiteService e;

    ih(AppMeasurementDynamiteService appMeasurementDynamiteService, com.google.android.gms.f.j.bi biVar, String str, String str2, boolean z) {
        this.e = appMeasurementDynamiteService;
        this.f8016a = biVar;
        this.f8017b = str;
        this.f8018c = str2;
        this.f8019d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.e.f7583a.s().a(this.f8016a, this.f8017b, this.f8018c, this.f8019d);
    }
}
