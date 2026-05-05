package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ae<TResult, TContinuationResult> implements ag<TResult>, e, g, h<TContinuationResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k<TResult, TContinuationResult> f7427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aj<TContinuationResult> f7428c;

    public ae(Executor executor, k<TResult, TContinuationResult> kVar, aj<TContinuationResult> ajVar) {
        this.f7426a = executor;
        this.f7427b = kVar;
        this.f7428c = ajVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        this.f7426a.execute(new ad(this, lVar));
    }

    @Override // com.google.android.gms.j.h
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f7428c.a(tcontinuationresult);
    }

    @Override // com.google.android.gms.j.g
    public final void onFailure(Exception exc) {
        this.f7428c.a(exc);
    }

    @Override // com.google.android.gms.j.e
    public final void a() {
        this.f7428c.f();
    }
}
