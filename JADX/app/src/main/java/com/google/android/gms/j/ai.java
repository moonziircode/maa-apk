package com.google.android.gms.j;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class ai implements Executor {
    ai() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
