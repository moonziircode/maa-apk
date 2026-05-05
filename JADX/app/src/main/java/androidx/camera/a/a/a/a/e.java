package androidx.camera.a.a.a.a;

import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
final class e implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Executor f861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f862b = Executors.newFixedThreadPool(2, new ThreadFactory() { // from class: androidx.camera.a.a.a.a.e.1

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AtomicInteger f864b = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f864b.getAndIncrement())));
            return thread;
        }
    });

    e() {
    }

    static Executor a() {
        if (f861a != null) {
            return f861a;
        }
        synchronized (e.class) {
            if (f861a == null) {
                f861a = new e();
            }
        }
        return f861a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f862b.execute(runnable);
    }
}
