package androidx.camera.a.a.a.a;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class d implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Executor f858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f859b = Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: androidx.camera.a.a.a.a.d.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    });

    d() {
    }

    static Executor a() {
        if (f858a != null) {
            return f858a;
        }
        synchronized (d.class) {
            if (f858a == null) {
                f858a = new d();
            }
        }
        return f858a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f859b.execute(runnable);
    }
}
