package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class x<TResult> implements ag<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7470b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f<TResult> f7471c;

    public x(Executor executor, f<TResult> fVar) {
        this.f7469a = executor;
        this.f7471c = fVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        synchronized (this.f7470b) {
            if (this.f7471c == null) {
                return;
            }
            this.f7469a.execute(new y(this, lVar));
        }
    }
}
