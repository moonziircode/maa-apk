package io.b.e.g;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends AtomicReferenceArray<Object> implements io.b.b.b, Runnable, Callable<Object> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f17237b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f17238c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f17239d = new Object();
    static final Object e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Runnable f17240a;

    public h(Runnable runnable, io.b.e.a.a aVar) {
        super(3);
        this.f17240a = runnable;
        lazySet(0, aVar);
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        run();
        return null;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        boolean zCompareAndSet;
        Object obj4;
        lazySet(2, Thread.currentThread());
        try {
            this.f17240a.run();
        } finally {
            try {
            } catch (Throwable th) {
                do {
                    if (obj == obj2) {
                        break;
                    } else if (obj == obj3) {
                        break;
                    }
                } while (!zCompareAndSet);
            }
        }
        lazySet(2, null);
        Object obj5 = get(0);
        if (obj5 != f17237b && compareAndSet(0, obj5, e) && obj5 != null) {
            ((io.b.e.a.a) obj5).c(this);
        }
        do {
            obj4 = get(1);
            if (obj4 == f17238c || obj4 == f17239d) {
                return;
            }
        } while (!compareAndSet(1, obj4, e));
    }

    public void a(Future<?> future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == e) {
                return;
            }
            if (obj == f17238c) {
                future.cancel(false);
                return;
            } else if (obj == f17239d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // io.b.b.b
    public void a() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        while (true) {
            Object obj5 = get(1);
            if (obj5 == e || obj5 == (obj3 = f17238c) || obj5 == (obj4 = f17239d)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj3 = obj4;
            }
            if (compareAndSet(1, obj5, obj3)) {
                if (obj5 != null) {
                    ((Future) obj5).cancel(z);
                }
            }
        }
        do {
            obj = get(0);
            if (obj == e || obj == (obj2 = f17237b) || obj == null) {
                return;
            }
        } while (!compareAndSet(0, obj, obj2));
        ((io.b.e.a.a) obj).c(this);
    }
}
