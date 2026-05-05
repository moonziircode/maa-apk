package androidx.camera.a.a.a.b;

import androidx.camera.a.ai;
import java.util.concurrent.Delayed;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
abstract class f<V> implements com.google.a.a.a.a<V> {
    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public abstract V get() throws ExecutionException;

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return true;
    }

    f() {
    }

    public static <V> com.google.a.a.a.a<V> a() {
        return c.f893a;
    }

    @Override // com.google.a.a.a.a
    public void a(Runnable runnable, Executor executor) {
        androidx.core.f.f.a(runnable);
        androidx.core.f.f.a(executor);
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            ai.d("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e);
        }
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException {
        androidx.core.f.f.a(timeUnit);
        return get();
    }

    static final class c<V> extends f<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f<Object> f893a = new c(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f894b;

        c(V v) {
            this.f894b = v;
        }

        @Override // androidx.camera.a.a.a.b.f, java.util.concurrent.Future
        public V get() {
            return this.f894b;
        }

        public String toString() {
            return super.toString() + "[status=SUCCESS, result=[" + this.f894b + "]]";
        }
    }

    static class a<V> extends f<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f892a;

        a(Throwable th) {
            this.f892a = th;
        }

        @Override // androidx.camera.a.a.a.b.f, java.util.concurrent.Future
        public V get() throws ExecutionException {
            throw new ExecutionException(this.f892a);
        }

        public String toString() {
            return super.toString() + "[status=FAILURE, cause=[" + this.f892a + "]]";
        }
    }

    static final class b<V> extends a<V> implements ScheduledFuture<V> {
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Delayed delayed) {
            return -1;
        }

        @Override // java.util.concurrent.Delayed
        public long getDelay(TimeUnit timeUnit) {
            return 0L;
        }

        b(Throwable th) {
            super(th);
        }
    }
}
