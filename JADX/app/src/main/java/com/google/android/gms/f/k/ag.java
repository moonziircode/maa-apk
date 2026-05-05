package com.google.android.gms.f.k;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ag implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.mlkit.common.b.n f6311a;

    private ag(com.google.mlkit.common.b.n nVar) {
        this.f6311a = nVar;
    }

    static Callable a(com.google.mlkit.common.b.n nVar) {
        return new ag(nVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f6311a.a();
    }
}
