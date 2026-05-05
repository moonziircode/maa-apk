package androidx.camera.a;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class j implements Executor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f1222c = new ThreadFactory() { // from class: androidx.camera.a.j.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f1225a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-core_camera_%d", Integer.valueOf(this.f1225a.getAndIncrement())));
            return thread;
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1223a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f1224b = b();

    j() {
    }

    void a(androidx.camera.a.a.n nVar) {
        ThreadPoolExecutor threadPoolExecutor;
        androidx.core.f.f.a(nVar);
        synchronized (this.f1223a) {
            if (this.f1224b.isShutdown()) {
                this.f1224b = b();
            }
            threadPoolExecutor = this.f1224b;
        }
        int iMax = Math.max(1, nVar.a().size());
        threadPoolExecutor.setMaximumPoolSize(iMax);
        threadPoolExecutor.setCorePoolSize(iMax);
    }

    void a() {
        synchronized (this.f1223a) {
            if (!this.f1224b.isShutdown()) {
                this.f1224b.shutdown();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        androidx.core.f.f.a(runnable);
        synchronized (this.f1223a) {
            this.f1224b.execute(runnable);
        }
    }

    private static ThreadPoolExecutor b() {
        return new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), f1222c);
    }
}
