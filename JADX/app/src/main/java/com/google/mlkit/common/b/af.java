package com.google.mlkit.common.b;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
final class af implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o f10831a;

    /* synthetic */ af(o oVar, ad adVar) {
        this.f10831a = oVar;
        com.google.android.gms.common.internal.q.a(((Thread) oVar.f10857d.getAndSet(Thread.currentThread())) == null);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f10831a.f10857d.set(null);
        this.f10831a.a();
    }
}
