package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class l implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f10326a = new l();

    private l() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
