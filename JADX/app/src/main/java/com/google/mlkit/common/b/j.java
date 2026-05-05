package com.google.mlkit.common.b;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class j extends com.google.android.gms.f.k.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ThreadLocal<Deque<Runnable>> f10843a = new ThreadLocal<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadPoolExecutor f10844b;

    public j() {
        final ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory(threadFactoryDefaultThreadFactory) { // from class: com.google.mlkit.common.b.v

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ThreadFactory f10867a;

            {
                this.f10867a = threadFactoryDefaultThreadFactory;
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                return this.f10867a.newThread(new Runnable(runnable) { // from class: com.google.mlkit.common.b.x

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    private final Runnable f10869a;

                    {
                        this.f10869a = runnable;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        j.b(this.f10869a);
                    }
                });
            }
        });
        this.f10844b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a(Deque<Runnable> deque, Runnable runnable) {
        com.google.android.gms.common.internal.q.a(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = deque.peekFirst();
            } while (runnable != null);
        }
    }

    static final /* synthetic */ void b(Runnable runnable) {
        f10843a.set(new ArrayDeque());
        runnable.run();
    }

    @Override // com.google.android.gms.f.k.r, com.google.android.gms.f.k.d
    protected final /* bridge */ /* synthetic */ Object a() {
        return this.f10844b;
    }

    @Override // com.google.android.gms.f.k.r
    protected final ExecutorService b() {
        return this.f10844b;
    }

    @Override // com.google.android.gms.f.k.r, java.util.concurrent.Executor
    public final void execute(final Runnable runnable) {
        Deque<Runnable> deque = f10843a.get();
        if (deque == null || deque.size() > 1) {
            this.f10844b.execute(new Runnable(runnable) { // from class: com.google.mlkit.common.b.w

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                private final Runnable f10868a;

                {
                    this.f10868a = runnable;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    j.a(j.f10843a.get(), this.f10868a);
                }
            });
        } else {
            a(deque, runnable);
        }
    }
}
