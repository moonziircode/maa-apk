package com.bumptech.glide.load.b.c;

import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ExecutorService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4048a = TimeUnit.SECONDS.toMillis(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile int f4049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ExecutorService f4050c;

    public static C0101a a() {
        return new C0101a(true).a(1).a("disk-cache");
    }

    public static a b() {
        return a().a();
    }

    public static C0101a c() {
        return new C0101a(false).a(h()).a("source");
    }

    public static a d() {
        return c().a();
    }

    public static a e() {
        return new a(new ThreadPoolExecutor(0, Reader.READ_DONE, f4048a, TimeUnit.MILLISECONDS, new SynchronousQueue(), new b("source-unlimited", c.f4063d, false)));
    }

    public static C0101a f() {
        return new C0101a(true).a(h() >= 4 ? 2 : 1).a("animation");
    }

    public static a g() {
        return f().a();
    }

    a(ExecutorService executorService) {
        this.f4050c = executorService;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f4050c.execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return this.f4050c.submit(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return this.f4050c.invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f4050c.invokeAll(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) this.f4050c.invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) this.f4050c.invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return this.f4050c.submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return this.f4050c.submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        this.f4050c.shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        return this.f4050c.shutdownNow();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return this.f4050c.isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return this.f4050c.isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f4050c.awaitTermination(j, timeUnit);
    }

    public String toString() {
        return this.f4050c.toString();
    }

    public static int h() {
        if (f4049b == 0) {
            f4049b = Math.min(4, com.bumptech.glide.load.b.c.b.a());
        }
        return f4049b;
    }

    public interface c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f4060a = new c() { // from class: com.bumptech.glide.load.b.c.a.c.1
            @Override // com.bumptech.glide.load.b.c.a.c
            public void a(Throwable th) {
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f4061b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f4062c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final c f4063d;

        void a(Throwable th);

        static {
            c cVar = new c() { // from class: com.bumptech.glide.load.b.c.a.c.2
                @Override // com.bumptech.glide.load.b.c.a.c
                public void a(Throwable th) {
                    if (th == null || !Log.isLoggable("GlideExecutor", 6)) {
                        return;
                    }
                    Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                }
            };
            f4061b = cVar;
            f4062c = new c() { // from class: com.bumptech.glide.load.b.c.a.c.3
                @Override // com.bumptech.glide.load.b.c.a.c
                public void a(Throwable th) {
                    if (th != null) {
                        throw new RuntimeException("Request threw uncaught throwable", th);
                    }
                }
            };
            f4063d = cVar;
        }
    }

    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f4055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f4056b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f4057c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4058d;

        b(String str, c cVar, boolean z) {
            this.f4057c = str;
            this.f4055a = cVar;
            this.f4056b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public synchronized Thread newThread(Runnable runnable) {
            Thread thread;
            thread = new Thread(runnable, "glide-" + this.f4057c + "-thread-" + this.f4058d) { // from class: com.bumptech.glide.load.b.c.a.b.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(9);
                    if (b.this.f4056b) {
                        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                    }
                    try {
                        super.run();
                    } catch (Throwable th) {
                        b.this.f4055a.a(th);
                    }
                }
            };
            this.f4058d = this.f4058d + 1;
            return thread;
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.b.c.a$a, reason: collision with other inner class name */
    public static final class C0101a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f4051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4052b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4053c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f4054d = c.f4063d;
        private String e;
        private long f;

        C0101a(boolean z) {
            this.f4051a = z;
        }

        public C0101a a(int i) {
            this.f4052b = i;
            this.f4053c = i;
            return this;
        }

        public C0101a a(String str) {
            this.e = str;
            return this;
        }

        public a a() {
            if (TextUtils.isEmpty(this.e)) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: " + this.e);
            }
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(this.f4052b, this.f4053c, this.f, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new b(this.e, this.f4054d, this.f4051a));
            if (this.f != 0) {
                threadPoolExecutor.allowCoreThreadTimeOut(true);
            }
            return new a(threadPoolExecutor);
        }
    }
}
