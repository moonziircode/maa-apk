package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class k implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4758a;

    k(Executor executor) {
        this.f4758a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f4758a.execute(new a(runnable));
    }

    static class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Runnable f4759a;

        a(Runnable runnable) {
            this.f4759a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4759a.run();
            } catch (Exception e) {
                com.google.android.datatransport.runtime.b.a.a("Executor", "Background execution failure.", (Throwable) e);
            }
        }
    }
}
