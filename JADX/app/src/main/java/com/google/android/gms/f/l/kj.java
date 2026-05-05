package com.google.android.gms.f.l;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class kj implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.mlkit.common.b.n f6865a;

    private kj(com.google.mlkit.common.b.n nVar) {
        this.f6865a = nVar;
    }

    static Callable a(com.google.mlkit.common.b.n nVar) {
        return new kj(nVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f6865a.a();
    }
}
