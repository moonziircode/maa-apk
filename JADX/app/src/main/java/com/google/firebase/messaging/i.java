package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class i implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f10321a = new i();

    private i() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
