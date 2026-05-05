package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class ab implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f7589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f7590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ cd f7591c;

    ab(cd cdVar, String str, long j) {
        this.f7591c = cdVar;
        this.f7589a = str;
        this.f7590b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        cd.b(this.f7591c, this.f7589a, this.f7590b);
    }
}
