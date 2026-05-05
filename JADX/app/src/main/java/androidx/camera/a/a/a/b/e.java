package androidx.camera.a.a.a.b;

import androidx.c.a.b;
import androidx.camera.a.a.a.b.f;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.a.a.c.a<?, ?> f885a = new androidx.a.a.c.a<Object, Object>() { // from class: androidx.camera.a.a.a.b.e.2
        @Override // androidx.a.a.c.a
        public Object apply(Object obj) {
            return obj;
        }
    };

    public static <V> com.google.a.a.a.a<V> a(V v) {
        if (v == null) {
            return f.a();
        }
        return new f.c(v);
    }

    public static <V> com.google.a.a.a.a<V> a(Throwable th) {
        return new f.a(th);
    }

    public static <V> ScheduledFuture<V> b(Throwable th) {
        return new f.b(th);
    }

    public static <I, O> com.google.a.a.a.a<O> a(com.google.a.a.a.a<I> aVar, androidx.camera.a.a.a.b.a<? super I, ? extends O> aVar2, Executor executor) {
        b bVar = new b(aVar2, aVar);
        aVar.a(bVar, executor);
        return bVar;
    }

    public static <I, O> com.google.a.a.a.a<O> a(com.google.a.a.a.a<I> aVar, final androidx.a.a.c.a<? super I, ? extends O> aVar2, Executor executor) {
        androidx.core.f.f.a(aVar2);
        return a(aVar, new androidx.camera.a.a.a.b.a<I, O>() { // from class: androidx.camera.a.a.a.b.e.1
            @Override // androidx.camera.a.a.a.b.a
            public com.google.a.a.a.a<O> apply(I i) {
                return e.a(aVar2.apply(i));
            }
        }, executor);
    }

    public static <V> void a(com.google.a.a.a.a<V> aVar, b.a<V> aVar2) {
        a(aVar, f885a, aVar2, androidx.camera.a.a.a.a.a.c());
    }

    public static <I, O> void a(com.google.a.a.a.a<I> aVar, androidx.a.a.c.a<? super I, ? extends O> aVar2, b.a<O> aVar3, Executor executor) {
        a(true, aVar, aVar2, aVar3, executor);
    }

    private static <I, O> void a(boolean z, final com.google.a.a.a.a<I> aVar, final androidx.a.a.c.a<? super I, ? extends O> aVar2, final b.a<O> aVar3, Executor executor) {
        androidx.core.f.f.a(aVar);
        androidx.core.f.f.a(aVar2);
        androidx.core.f.f.a(aVar3);
        androidx.core.f.f.a(executor);
        a(aVar, new c<I>() { // from class: androidx.camera.a.a.a.b.e.3
            @Override // androidx.camera.a.a.a.b.c
            public void a(I i) {
                try {
                    aVar3.a(aVar2.apply(i));
                } catch (Throwable th) {
                    aVar3.a(th);
                }
            }

            @Override // androidx.camera.a.a.a.b.c
            public void a(Throwable th) {
                aVar3.a(th);
            }
        }, executor);
        if (z) {
            aVar3.a(new Runnable() { // from class: androidx.camera.a.a.a.b.e.4
                @Override // java.lang.Runnable
                public void run() {
                    aVar.cancel(true);
                }
            }, androidx.camera.a.a.a.a.a.c());
        }
    }

    public static <V> com.google.a.a.a.a<V> a(final com.google.a.a.a.a<V> aVar) {
        androidx.core.f.f.a(aVar);
        return aVar.isDone() ? aVar : androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.a.a.b.-$$Lambda$e$5IsHsMsgPpKG-nG-Abxmm01Bz4w
            @Override // androidx.c.a.b.c
            public final Object attachCompleter(b.a aVar2) {
                return e.b(aVar, aVar2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(com.google.a.a.a.a aVar, b.a aVar2) throws Exception {
        a(false, aVar, f885a, aVar2, androidx.camera.a.a.a.a.a.c());
        return "nonCancellationPropagating[" + aVar + "]";
    }

    public static <V> com.google.a.a.a.a<List<V>> a(Collection<? extends com.google.a.a.a.a<? extends V>> collection) {
        return new g(new ArrayList(collection), false, androidx.camera.a.a.a.a.a.c());
    }

    public static <V> com.google.a.a.a.a<List<V>> b(Collection<? extends com.google.a.a.a.a<? extends V>> collection) {
        return new g(new ArrayList(collection), true, androidx.camera.a.a.a.a.a.c());
    }

    public static <V> void a(com.google.a.a.a.a<V> aVar, c<? super V> cVar, Executor executor) {
        androidx.core.f.f.a(cVar);
        aVar.a(new a(aVar, cVar), executor);
    }

    private static final class a<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f890a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<? super V> f891b;

        a(Future<V> future, c<? super V> cVar) {
            this.f890a = future;
            this.f891b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f891b.a(e.a((Future) this.f890a));
            } catch (Error e) {
                e = e;
                this.f891b.a(e);
            } catch (RuntimeException e2) {
                e = e2;
                this.f891b.a(e);
            } catch (ExecutionException e3) {
                this.f891b.a(e3.getCause());
            }
        }

        public String toString() {
            return getClass().getSimpleName() + "," + this.f891b;
        }
    }

    public static <V> V a(Future<V> future) throws ExecutionException {
        androidx.core.f.f.a(future.isDone(), "Future was expected to be done, " + future);
        return (V) b(future);
    }

    public static <V> V b(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }
}
