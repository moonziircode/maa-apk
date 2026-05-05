package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f7586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cd f7587c;

    a(cd cdVar, String str, long j) {
        this.f7587c = cdVar;
        this.f7585a = str;
        this.f7586b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cd.a(this.f7587c, this.f7585a, this.f7586b);
    }
}
