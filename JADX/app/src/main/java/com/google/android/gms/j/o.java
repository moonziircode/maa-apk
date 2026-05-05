package com.google.android.gms.j;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    interface a<T> extends e, g, h<T> {
    }

    public static <TResult> l<TResult> a(TResult tresult) {
        aj ajVar = new aj();
        ajVar.a(tresult);
        return ajVar;
    }

    private static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final CountDownLatch f7448a;

        private b() {
            this.f7448a = new CountDownLatch(1);
        }

        @Override // com.google.android.gms.j.h
        public final void onSuccess(Object obj) {
            this.f7448a.countDown();
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            this.f7448a.countDown();
        }

        @Override // com.google.android.gms.j.e
        public final void a() {
            this.f7448a.countDown();
        }

        public final void b() throws InterruptedException {
            this.f7448a.await();
        }

        public final boolean a(long j, TimeUnit timeUnit) throws InterruptedException {
            return this.f7448a.await(j, timeUnit);
        }

        /* synthetic */ b(an anVar) {
            this();
        }
    }

    public static <TResult> l<TResult> a(Exception exc) {
        aj ajVar = new aj();
        ajVar.a(exc);
        return ajVar;
    }

    private static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f7449a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f7450b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final aj<Void> f7451c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f7452d;
        private int e;
        private int f;
        private Exception g;
        private boolean h;

        public c(int i, aj<Void> ajVar) {
            this.f7450b = i;
            this.f7451c = ajVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            synchronized (this.f7449a) {
                this.e++;
                this.g = exc;
                b();
            }
        }

        @Override // com.google.android.gms.j.h
        public final void onSuccess(Object obj) {
            synchronized (this.f7449a) {
                this.f7452d++;
                b();
            }
        }

        @Override // com.google.android.gms.j.e
        public final void a() {
            synchronized (this.f7449a) {
                this.f++;
                this.h = true;
                b();
            }
        }

        private final void b() {
            if (this.f7452d + this.e + this.f == this.f7450b) {
                if (this.g != null) {
                    aj<Void> ajVar = this.f7451c;
                    int i = this.e;
                    int i2 = this.f7450b;
                    StringBuilder sb = new StringBuilder(54);
                    sb.append(i);
                    sb.append(" out of ");
                    sb.append(i2);
                    sb.append(" underlying tasks failed");
                    ajVar.a(new ExecutionException(sb.toString(), this.g));
                    return;
                }
                if (this.h) {
                    this.f7451c.f();
                } else {
                    this.f7451c.a((Void) null);
                }
            }
        }
    }

    public static <TResult> l<TResult> a() {
        aj ajVar = new aj();
        ajVar.f();
        return ajVar;
    }

    @Deprecated
    public static <TResult> l<TResult> a(Executor executor, Callable<TResult> callable) {
        com.google.android.gms.common.internal.q.a(executor, "Executor must not be null");
        com.google.android.gms.common.internal.q.a(callable, "Callback must not be null");
        aj ajVar = new aj();
        executor.execute(new an(ajVar, callable));
        return ajVar;
    }

    public static <TResult> TResult a(l<TResult> lVar) throws ExecutionException, InterruptedException {
        com.google.android.gms.common.internal.q.a();
        com.google.android.gms.common.internal.q.a(lVar, "Task must not be null");
        if (lVar.a()) {
            return (TResult) b(lVar);
        }
        b bVar = new b(null);
        a(lVar, bVar);
        bVar.b();
        return (TResult) b(lVar);
    }

    public static <TResult> TResult a(l<TResult> lVar, long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        com.google.android.gms.common.internal.q.a();
        com.google.android.gms.common.internal.q.a(lVar, "Task must not be null");
        com.google.android.gms.common.internal.q.a(timeUnit, "TimeUnit must not be null");
        if (lVar.a()) {
            return (TResult) b(lVar);
        }
        b bVar = new b(null);
        a(lVar, bVar);
        if (!bVar.a(j, timeUnit)) {
            throw new TimeoutException("Timed out waiting for Task");
        }
        return (TResult) b(lVar);
    }

    public static l<Void> a(Collection<? extends l<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return a((Object) null);
        }
        Iterator<? extends l<?>> it = collection.iterator();
        while (it.hasNext()) {
            Objects.requireNonNull(it.next(), "null tasks are not accepted");
        }
        aj ajVar = new aj();
        c cVar = new c(collection.size(), ajVar);
        Iterator<? extends l<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            a(it2.next(), cVar);
        }
        return ajVar;
    }

    public static l<Void> a(l<?>... lVarArr) {
        if (lVarArr == null || lVarArr.length == 0) {
            return a((Object) null);
        }
        return a((Collection<? extends l<?>>) Arrays.asList(lVarArr));
    }

    public static l<List<l<?>>> b(Collection<? extends l<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return a(Collections.emptyList());
        }
        return a(collection).b(new ao(collection));
    }

    public static l<List<l<?>>> b(l<?>... lVarArr) {
        if (lVarArr == null || lVarArr.length == 0) {
            return a(Collections.emptyList());
        }
        return b(Arrays.asList(lVarArr));
    }

    private static <TResult> TResult b(l<TResult> lVar) throws ExecutionException {
        if (lVar.b()) {
            return lVar.d();
        }
        if (lVar.c()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(lVar.e());
    }

    private static <T> void a(l<T> lVar, a<? super T> aVar) {
        lVar.a(n.f7446b, (h<? super T>) aVar);
        lVar.a(n.f7446b, (g) aVar);
        lVar.a(n.f7446b, (e) aVar);
    }
}
