package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class aa<TResult> implements ag<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7417b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g f7418c;

    public aa(Executor executor, g gVar) {
        this.f7416a = executor;
        this.f7418c = gVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        if (lVar.b() || lVar.c()) {
            return;
        }
        synchronized (this.f7417b) {
            if (this.f7418c == null) {
                return;
            }
            this.f7416a.execute(new z(this, lVar));
        }
    }
}
