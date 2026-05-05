package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class f implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f10314a = new f();

    private f() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
