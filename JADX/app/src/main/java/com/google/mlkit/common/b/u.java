package com.google.mlkit.common.b;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
enum u implements Executor {
    INSTANCE;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g.b().f10840c.post(runnable);
    }
}
