package androidx.camera.a.a.a.b;

import androidx.c.a.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class g<V> implements com.google.a.a.a.a<List<V>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    List<? extends com.google.a.a.a.a<? extends V>> f895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    List<V> f896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b.a<List<V>> f897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f898d;
    private final AtomicInteger e;
    private final com.google.a.a.a.a<List<V>> f = androidx.c.a.b.a(new b.c<List<V>>() { // from class: androidx.camera.a.a.a.b.g.1
        @Override // androidx.c.a.b.c
        public Object attachCompleter(b.a<List<V>> aVar) {
            androidx.core.f.f.a(g.this.f897c == null, "The result can only set once!");
            g.this.f897c = aVar;
            return "ListFuture[" + this + "]";
        }
    });

    g(List<? extends com.google.a.a.a.a<? extends V>> list, boolean z, Executor executor) {
        this.f895a = (List) androidx.core.f.f.a(list);
        this.f896b = new ArrayList(list.size());
        this.f898d = z;
        this.e = new AtomicInteger(list.size());
        a(executor);
    }

    private void a(Executor executor) {
        a(new Runnable() { // from class: androidx.camera.a.a.a.b.g.2
            @Override // java.lang.Runnable
            public void run() {
                g.this.f896b = null;
                g.this.f895a = null;
            }
        }, androidx.camera.a.a.a.a.a.c());
        if (this.f895a.isEmpty()) {
            this.f897c.a(new ArrayList(this.f896b));
            return;
        }
        for (int i = 0; i < this.f895a.size(); i++) {
            this.f896b.add(null);
        }
        List<? extends com.google.a.a.a.a<? extends V>> list = this.f895a;
        for (final int i2 = 0; i2 < list.size(); i2++) {
            final com.google.a.a.a.a<? extends V> aVar = list.get(i2);
            aVar.a(new Runnable() { // from class: androidx.camera.a.a.a.b.g.3
                @Override // java.lang.Runnable
                public void run() {
                    g.this.a(i2, aVar);
                }
            }, executor);
        }
    }

    void a(int i, Future<? extends V> future) {
        b.a<List<V>> aVar;
        ArrayList arrayList;
        int iDecrementAndGet;
        List<V> list = this.f896b;
        if (isDone() || list == null) {
            androidx.core.f.f.a(this.f898d, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        androidx.core.f.f.a(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i, (V) e.b(future));
                        iDecrementAndGet = this.e.decrementAndGet();
                        androidx.core.f.f.a(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                    } catch (Error e) {
                        this.f897c.a(e);
                        int iDecrementAndGet2 = this.e.decrementAndGet();
                        androidx.core.f.f.a(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List<V> list2 = this.f896b;
                            if (list2 != null) {
                                aVar = this.f897c;
                                arrayList = new ArrayList(list2);
                            }
                            androidx.core.f.f.b(isDone());
                        }
                        return;
                    } catch (CancellationException unused) {
                        if (this.f898d) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.e.decrementAndGet();
                        androidx.core.f.f.a(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List<V> list3 = this.f896b;
                            if (list3 != null) {
                                aVar = this.f897c;
                                arrayList = new ArrayList(list3);
                            }
                            androidx.core.f.f.b(isDone());
                        }
                        return;
                    }
                } catch (RuntimeException e2) {
                    if (this.f898d) {
                        this.f897c.a(e2);
                    }
                    int iDecrementAndGet4 = this.e.decrementAndGet();
                    androidx.core.f.f.a(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List<V> list4 = this.f896b;
                        if (list4 != null) {
                            aVar = this.f897c;
                            arrayList = new ArrayList(list4);
                        }
                        androidx.core.f.f.b(isDone());
                    }
                    return;
                }
            } catch (ExecutionException e3) {
                if (this.f898d) {
                    this.f897c.a(e3.getCause());
                }
                int iDecrementAndGet5 = this.e.decrementAndGet();
                androidx.core.f.f.a(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List<V> list5 = this.f896b;
                    if (list5 != null) {
                        aVar = this.f897c;
                        arrayList = new ArrayList(list5);
                    }
                    androidx.core.f.f.b(isDone());
                }
                return;
            }
            if (iDecrementAndGet == 0) {
                List<V> list6 = this.f896b;
                if (list6 != null) {
                    aVar = this.f897c;
                    arrayList = new ArrayList(list6);
                    aVar.a(arrayList);
                    return;
                }
                androidx.core.f.f.b(isDone());
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.e.decrementAndGet();
            androidx.core.f.f.a(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List<V> list7 = this.f896b;
                if (list7 != null) {
                    this.f897c.a(new ArrayList(list7));
                } else {
                    androidx.core.f.f.b(isDone());
                }
            }
            throw th;
        }
    }

    @Override // com.google.a.a.a.a
    public void a(Runnable runnable, Executor executor) {
        this.f.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        List<? extends com.google.a.a.a.a<? extends V>> list = this.f895a;
        if (list != null) {
            Iterator<? extends com.google.a.a.a.a<? extends V>> it = list.iterator();
            while (it.hasNext()) {
                it.next().cancel(z);
            }
        }
        return this.f.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f.isDone();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<V> get() throws ExecutionException, InterruptedException {
        b();
        return this.f.get();
    }

    @Override // java.util.concurrent.Future
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<V> get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.f.get(j, timeUnit);
    }

    private void b() throws InterruptedException {
        List<? extends com.google.a.a.a.a<? extends V>> list = this.f895a;
        if (list == null || isDone()) {
            return;
        }
        for (com.google.a.a.a.a<? extends V> aVar : list) {
            while (!aVar.isDone()) {
                try {
                    aVar.get();
                } catch (Error e) {
                    throw e;
                } catch (InterruptedException e2) {
                    throw e2;
                } catch (Throwable unused) {
                    if (this.f898d) {
                        return;
                    }
                }
            }
        }
    }
}
