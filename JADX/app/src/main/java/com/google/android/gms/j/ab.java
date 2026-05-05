package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ab<TResult> implements ag<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7420b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private h<? super TResult> f7421c;

    public ab(Executor executor, h<? super TResult> hVar) {
        this.f7419a = executor;
        this.f7421c = hVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        if (lVar.b()) {
            synchronized (this.f7420b) {
                if (this.f7421c == null) {
                    return;
                }
                this.f7419a.execute(new ac(this, lVar));
            }
        }
    }
}
