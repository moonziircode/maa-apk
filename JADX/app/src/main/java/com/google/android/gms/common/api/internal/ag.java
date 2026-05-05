package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class ag implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ com.google.android.gms.h.a.n f4970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ af f4971b;

    ag(af afVar, com.google.android.gms.h.a.n nVar) {
        this.f4971b = afVar;
        this.f4970a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4971b.b(this.f4970a);
    }
}
