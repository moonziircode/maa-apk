package rx.c.e;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadFactory f18438a = new ThreadFactory() { // from class: rx.c.e.c.1
        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            throw new AssertionError("No threads allowed.");
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f18439b;

    public c(String str) {
        this.f18439b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.f18439b + incrementAndGet());
        thread.setDaemon(true);
        return thread;
    }
}
