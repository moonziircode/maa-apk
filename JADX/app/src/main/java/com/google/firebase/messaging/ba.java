package com.google.firebase.messaging;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class ba implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Executor f10293a = new ba();

    private ba() {
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
