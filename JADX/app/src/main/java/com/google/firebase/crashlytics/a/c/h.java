package com.google.firebase.crashlytics.a.c;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f9675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.j.l<Void> f9676b = com.google.android.gms.j.o.a((Object) null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9677c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Boolean> f9678d = new ThreadLocal<>();

    public h(Executor executor) {
        this.f9675a = executor;
        executor.execute(new Runnable() { // from class: com.google.firebase.crashlytics.a.c.h.1
            @Override // java.lang.Runnable
            public void run() {
                h.this.f9678d.set(true);
            }
        });
    }

    public Executor a() {
        return this.f9675a;
    }

    private boolean c() {
        return Boolean.TRUE.equals(this.f9678d.get());
    }

    public void b() {
        if (!c()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    com.google.android.gms.j.l<Void> a(final Runnable runnable) {
        return a(new Callable<Void>() { // from class: com.google.firebase.crashlytics.a.c.h.2
            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void call() throws Exception {
                runnable.run();
                return null;
            }
        });
    }

    private <T> com.google.android.gms.j.c<Void, T> c(final Callable<T> callable) {
        return new com.google.android.gms.j.c<Void, T>() { // from class: com.google.firebase.crashlytics.a.c.h.3
            @Override // com.google.android.gms.j.c
            public T then(com.google.android.gms.j.l<Void> lVar) throws Exception {
                return (T) callable.call();
            }
        };
    }

    private <T> com.google.android.gms.j.l<Void> a(com.google.android.gms.j.l<T> lVar) {
        return lVar.a(this.f9675a, (com.google.android.gms.j.c<T, TContinuationResult>) new com.google.android.gms.j.c<T, Void>() { // from class: com.google.firebase.crashlytics.a.c.h.4
            @Override // com.google.android.gms.j.c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Void then(com.google.android.gms.j.l<T> lVar2) throws Exception {
                return null;
            }
        });
    }

    public <T> com.google.android.gms.j.l<T> a(Callable<T> callable) {
        com.google.android.gms.j.l<T> lVarA;
        synchronized (this.f9677c) {
            lVarA = this.f9676b.a(this.f9675a, (com.google.android.gms.j.c<Void, TContinuationResult>) c(callable));
            this.f9676b = a(lVarA);
        }
        return lVarA;
    }

    public <T> com.google.android.gms.j.l<T> b(Callable<com.google.android.gms.j.l<T>> callable) {
        com.google.android.gms.j.l<T> lVarB;
        synchronized (this.f9677c) {
            lVarB = this.f9676b.b(this.f9675a, c(callable));
            this.f9676b = a(lVarB);
        }
        return lVarB;
    }
}
