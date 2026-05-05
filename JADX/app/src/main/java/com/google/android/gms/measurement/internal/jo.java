package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class jo implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ jx f8091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jw f8092b;

    jo(jw jwVar, jx jxVar) {
        this.f8092b = jwVar;
        this.f8091a = jxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jw.a(this.f8092b, this.f8091a);
        this.f8092b.w();
    }
}
