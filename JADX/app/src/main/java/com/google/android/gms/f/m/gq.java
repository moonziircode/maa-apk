package com.google.android.gms.f.m;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class gq implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.mlkit.common.b.n f7310a;

    private gq(com.google.mlkit.common.b.n nVar) {
        this.f7310a = nVar;
    }

    static Callable a(com.google.mlkit.common.b.n nVar) {
        return new gq(nVar);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return this.f7310a.a();
    }
}
