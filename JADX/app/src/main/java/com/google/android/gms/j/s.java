package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class s<TResult, TContinuationResult> implements ag<TResult>, e, g, h<TContinuationResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<TResult, l<TContinuationResult>> f7459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aj<TContinuationResult> f7460c;

    public s(Executor executor, c<TResult, l<TContinuationResult>> cVar, aj<TContinuationResult> ajVar) {
        this.f7458a = executor;
        this.f7459b = cVar;
        this.f7460c = ajVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        this.f7458a.execute(new u(this, lVar));
    }

    @Override // com.google.android.gms.j.h
    public final void onSuccess(TContinuationResult tcontinuationresult) {
        this.f7460c.a(tcontinuationresult);
    }

    @Override // com.google.android.gms.j.g
    public final void onFailure(Exception exc) {
        this.f7460c.a(exc);
    }

    @Override // com.google.android.gms.j.e
    public final void a() {
        this.f7460c.f();
    }
}
