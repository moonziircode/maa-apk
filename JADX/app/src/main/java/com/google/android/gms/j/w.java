package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class w<TResult> implements ag<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f7466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f7467b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private e f7468c;

    public w(Executor executor, e eVar) {
        this.f7466a = executor;
        this.f7468c = eVar;
    }

    @Override // com.google.android.gms.j.ag
    public final void a(l<TResult> lVar) {
        if (lVar.c()) {
            synchronized (this.f7467b) {
                if (this.f7468c == null) {
                    return;
                }
                this.f7466a.execute(new v(this));
            }
        }
    }
}
