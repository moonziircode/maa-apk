package com.google.mlkit.common.b;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f10855b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f10854a = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Queue<ae> f10856c = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<Thread> f10857d = new AtomicReference<>();

    /* JADX INFO: Access modifiers changed from: private */
    public final void a() {
        synchronized (this.f10854a) {
            if (this.f10856c.isEmpty()) {
                this.f10855b = false;
            } else {
                ae aeVarRemove = this.f10856c.remove();
                b(aeVarRemove.f10829a, aeVarRemove.f10830b);
            }
        }
    }

    private final void b(Executor executor, final Runnable runnable) {
        try {
            executor.execute(new Runnable(this, runnable) { // from class: com.google.mlkit.common.b.ac

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final o f10827a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                private final Runnable f10828b;

                {
                    this.f10827a = this;
                    this.f10828b = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    o oVar = this.f10827a;
                    Runnable runnable2 = this.f10828b;
                    af afVar = new af(oVar, null);
                    try {
                        runnable2.run();
                        afVar.close();
                    } catch (Throwable th) {
                        try {
                            afVar.close();
                        } catch (Throwable th2) {
                            com.google.android.gms.f.k.y.a(th, th2);
                        }
                        throw th;
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
            a();
        }
    }

    public void a(Executor executor, Runnable runnable) {
        synchronized (this.f10854a) {
            if (this.f10855b) {
                this.f10856c.add(new ae(executor, runnable, null));
            } else {
                this.f10855b = true;
                b(executor, runnable);
            }
        }
    }
}
