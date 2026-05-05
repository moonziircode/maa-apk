package com.google.android.gms.d;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ad implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f5268a = new ad();

    private ad() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
