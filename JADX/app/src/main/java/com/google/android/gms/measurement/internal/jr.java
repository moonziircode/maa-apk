package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class jr implements Callable<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ kk f8096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ jw f8097b;

    jr(jw jwVar, kk kkVar) {
        this.f8097b = jwVar;
        this.f8096a = kkVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        if (this.f8097b.a((String) com.google.android.gms.common.internal.q.a(this.f8096a.f8140a)).e() && h.a(this.f8096a.v).e()) {
            return this.f8097b.a(this.f8096a).u();
        }
        this.f8097b.y_().h().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
