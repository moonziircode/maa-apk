package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class jh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.gms.common.util.f f8082a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f8083b;

    public jh(com.google.android.gms.common.util.f fVar) {
        com.google.android.gms.common.internal.q.a(fVar);
        this.f8082a = fVar;
    }

    public final void a() {
        this.f8083b = 0L;
    }

    public final boolean a(long j) {
        return this.f8083b == 0 || this.f8082a.b() - this.f8083b >= 3600000;
    }

    public final void b() {
        this.f8083b = this.f8082a.b();
    }
}
