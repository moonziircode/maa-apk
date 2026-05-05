package com.bumptech.glide.h;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Executor f3899a = new Executor() { // from class: com.bumptech.glide.h.e.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f3901a = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f3901a.post(runnable);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Executor f3900b = new Executor() { // from class: com.bumptech.glide.h.e.2
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            runnable.run();
        }
    };

    public static Executor a() {
        return f3899a;
    }

    public static Executor b() {
        return f3900b;
    }
}
