package com.google.android.gms.j;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Executor f7445a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Executor f7446b = new ai();

    private static final class a implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f7447a = new com.google.android.gms.f.o.b(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f7447a.post(runnable);
        }
    }
}
