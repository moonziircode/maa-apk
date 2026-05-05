package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class r<TResult, TContinuationResult> implements ag<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c<TResult, TContinuationResult> f7456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final aj<TContinuationResult> f7457c;

    public r(Executor executor, c<TResult, TContinuationResult> cVar, aj<TContinuationResult> ajVar) {
        this.f7455a = executor;
        this.f7456b = cVar;
        this.f7457c = ajVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        this.f7455a.execute(new t(this, lVar));
    }
}
