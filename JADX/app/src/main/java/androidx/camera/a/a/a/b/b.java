package androidx.camera.a.a.a.b;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    volatile com.google.a.a.a.a<? extends O> f877a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a<? super I, ? extends O> f878c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BlockingQueue<Boolean> f879d = new LinkedBlockingQueue(1);
    private final CountDownLatch e = new CountDownLatch(1);
    private com.google.a.a.a.a<? extends I> f;

    b(a<? super I, ? extends O> aVar, com.google.a.a.a.a<? extends I> aVar2) {
        this.f878c = (a) androidx.core.f.f.a(aVar);
        this.f = (com.google.a.a.a.a) androidx.core.f.f.a(aVar2);
    }

    @Override // androidx.camera.a.a.a.b.d, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            com.google.a.a.a.a<? extends I> aVar = this.f;
            if (aVar != null) {
                aVar.get();
            }
            this.e.await();
            com.google.a.a.a.a<? extends O> aVar2 = this.f877a;
            if (aVar2 != null) {
                aVar2.get();
            }
        }
        return (O) super.get();
    }

    @Override // androidx.camera.a.a.a.b.d, java.util.concurrent.Future
    public O get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            if (timeUnit != TimeUnit.NANOSECONDS) {
                j = TimeUnit.NANOSECONDS.convert(j, timeUnit);
                timeUnit = TimeUnit.NANOSECONDS;
            }
            com.google.a.a.a.a<? extends I> aVar = this.f;
            if (aVar != null) {
                long jNanoTime = System.nanoTime();
                aVar.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.e.await(j, timeUnit)) {
                throw new TimeoutException();
            }
            j -= Math.max(0L, System.nanoTime() - jNanoTime2);
            com.google.a.a.a.a<? extends O> aVar2 = this.f877a;
            if (aVar2 != null) {
                aVar2.get(j, timeUnit);
            }
        }
        return (O) super.get(j, timeUnit);
    }

    @Override // androidx.camera.a.a.a.b.d, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        if (!super.cancel(z)) {
            return false;
        }
        a((BlockingQueue<Boolean>) this.f879d, Boolean.valueOf(z));
        a(this.f, z);
        a(this.f877a, z);
        return true;
    }

    private void a(Future<?> future, boolean z) {
        if (future != null) {
            future.cancel(z);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        final com.google.a.a.a.a<? extends O> aVarApply;
        try {
        } catch (Exception e) {
            a((Throwable) e);
        }
        try {
            try {
                try {
                    aVarApply = this.f878c.apply(e.b(this.f));
                    this.f877a = aVarApply;
                } catch (Error e2) {
                    a((Throwable) e2);
                } catch (UndeclaredThrowableException e3) {
                    a(e3.getCause());
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e4) {
                a(e4.getCause());
            }
            if (isCancelled()) {
                aVarApply.cancel(((Boolean) a(this.f879d)).booleanValue());
                this.f877a = null;
                this.f878c = null;
                this.f = null;
                this.e.countDown();
                return;
            }
            aVarApply.a(new Runnable() { // from class: androidx.camera.a.a.a.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            b.this.a(e.b(aVarApply));
                        } catch (CancellationException unused2) {
                            b.this.cancel(false);
                            b.this.f877a = null;
                            return;
                        } catch (ExecutionException e5) {
                            b.this.a(e5.getCause());
                        }
                        b.this.f877a = null;
                    } catch (Throwable th) {
                        b.this.f877a = null;
                        throw th;
                    }
                }
            }, androidx.camera.a.a.a.a.a.c());
            this.f878c = null;
            this.f = null;
            this.e.countDown();
        } catch (Throwable th) {
            this.f878c = null;
            this.f = null;
            this.e.countDown();
            throw th;
        }
    }

    private <E> E a(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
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
        return eTake;
    }

    private <E> void a(BlockingQueue<E> blockingQueue, E e) {
        boolean z = false;
        while (true) {
            try {
                blockingQueue.put(e);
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
    }
}
