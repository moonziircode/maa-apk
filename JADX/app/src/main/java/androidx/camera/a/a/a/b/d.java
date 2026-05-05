package androidx.camera.a.a.a.b;

import androidx.c.a.b;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class d<V> implements com.google.a.a.a.a<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.a.a.a.a<V> f882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b.a<V> f883b;

    public static <V> d<V> a(com.google.a.a.a.a<V> aVar) {
        return aVar instanceof d ? (d) aVar : new d<>(aVar);
    }

    public final <T> d<T> a(a<? super V, T> aVar, Executor executor) {
        return (d) e.a(this, aVar, executor);
    }

    public final <T> d<T> a(androidx.a.a.c.a<? super V, T> aVar, Executor executor) {
        return (d) e.a(this, aVar, executor);
    }

    d(com.google.a.a.a.a<V> aVar) {
        this.f882a = (com.google.a.a.a.a) androidx.core.f.f.a(aVar);
    }

    d() {
        this.f882a = androidx.c.a.b.a(new b.c<V>() { // from class: androidx.camera.a.a.a.b.d.1
            @Override // androidx.c.a.b.c
            public Object attachCompleter(b.a<V> aVar) {
                androidx.core.f.f.a(d.this.f883b == null, "The result can only set once!");
                d.this.f883b = aVar;
                return "FutureChain[" + d.this + "]";
            }
        });
    }

    @Override // com.google.a.a.a.a
    public void a(Runnable runnable, Executor executor) {
        this.f882a.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.f882a.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f882a.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f882a.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.f882a.get();
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f882a.get(j, timeUnit);
    }

    boolean a(V v) {
        b.a<V> aVar = this.f883b;
        if (aVar != null) {
            return aVar.a(v);
        }
        return false;
    }

    boolean a(Throwable th) {
        b.a<V> aVar = this.f883b;
        if (aVar != null) {
            return aVar.a(th);
        }
        return false;
    }
}
