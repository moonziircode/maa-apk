package com.google.mlkit.common.b;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f10846b = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final o f10845a = new o();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f10847c = new AtomicBoolean(false);

    public <T> com.google.android.gms.j.l<T> a(final Executor executor, final Callable<T> callable, final com.google.android.gms.j.a aVar) {
        com.google.android.gms.common.internal.q.a(this.f10846b.get() > 0);
        if (aVar.a()) {
            return com.google.android.gms.j.o.a();
        }
        final com.google.android.gms.j.b bVar = new com.google.android.gms.j.b();
        final com.google.android.gms.j.m mVar = new com.google.android.gms.j.m(bVar.a());
        this.f10845a.a(new Executor(executor, aVar, bVar, mVar) { // from class: com.google.mlkit.common.b.z

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Executor f10871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.android.gms.j.a f10872b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final com.google.android.gms.j.b f10873c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final com.google.android.gms.j.m f10874d;

            {
                this.f10871a = executor;
                this.f10872b = aVar;
                this.f10873c = bVar;
                this.f10874d = mVar;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Executor executor2 = this.f10871a;
                com.google.android.gms.j.a aVar2 = this.f10872b;
                com.google.android.gms.j.b bVar2 = this.f10873c;
                com.google.android.gms.j.m mVar2 = this.f10874d;
                try {
                    executor2.execute(runnable);
                } catch (RuntimeException e) {
                    if (aVar2.a()) {
                        bVar2.b();
                    } else {
                        mVar2.a((Exception) e);
                    }
                    throw e;
                }
            }
        }, new Runnable(this, aVar, bVar, callable, mVar) { // from class: com.google.mlkit.common.b.aa

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f10822a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final com.google.android.gms.j.a f10823b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final com.google.android.gms.j.b f10824c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final Callable f10825d;
            private final com.google.android.gms.j.m e;

            {
                this.f10822a = this;
                this.f10823b = aVar;
                this.f10824c = bVar;
                this.f10825d = callable;
                this.e = mVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f10822a.a(this.f10823b, this.f10824c, this.f10825d, this.e);
            }
        });
        return mVar.a();
    }

    public void a() {
        this.f10846b.incrementAndGet();
    }

    final /* synthetic */ void a(com.google.android.gms.j.a aVar, com.google.android.gms.j.b bVar, Callable callable, com.google.android.gms.j.m mVar) {
        try {
            if (aVar.a()) {
                bVar.b();
                return;
            }
            try {
                if (!this.f10847c.get()) {
                    b();
                    this.f10847c.set(true);
                }
                if (aVar.a()) {
                    bVar.b();
                    return;
                }
                Object objCall = callable.call();
                if (aVar.a()) {
                    bVar.b();
                } else {
                    mVar.a(objCall);
                }
            } catch (RuntimeException e) {
                throw new com.google.mlkit.common.a("Internal error has occurred when executing ML Kit tasks", 13, e);
            }
        } catch (Exception e2) {
            if (aVar.a()) {
                bVar.b();
            } else {
                mVar.a(e2);
            }
        }
    }

    public void a(Executor executor) {
        com.google.android.gms.common.internal.q.a(this.f10846b.get() > 0);
        this.f10845a.a(executor, new Runnable(this) { // from class: com.google.mlkit.common.b.y

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final k f10870a;

            {
                this.f10870a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f10870a.d();
            }
        });
    }

    public abstract void b() throws com.google.mlkit.common.a;

    protected abstract void c();

    final /* synthetic */ void d() {
        int iDecrementAndGet = this.f10846b.decrementAndGet();
        com.google.android.gms.common.internal.q.a(iDecrementAndGet >= 0);
        if (iDecrementAndGet == 0) {
            c();
            this.f10847c.set(false);
        }
    }
}
