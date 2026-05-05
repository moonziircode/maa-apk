package com.bumptech.glide.load.b;

import android.os.Process;
import com.bumptech.glide.load.b.p;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<com.bumptech.glide.load.g, b> f3974a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f3975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f3976c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReferenceQueue<p<?>> f3977d;
    private p.a e;
    private volatile boolean f;
    private volatile InterfaceC0099a g;

    /* JADX INFO: renamed from: com.bumptech.glide.load.b.a$a, reason: collision with other inner class name */
    interface InterfaceC0099a {
        void a();
    }

    a(boolean z) {
        this(z, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.b.a.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.b.a.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    a(boolean z, Executor executor) {
        this.f3974a = new HashMap();
        this.f3977d = new ReferenceQueue<>();
        this.f3975b = z;
        this.f3976c = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.b.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.a();
            }
        });
    }

    void a(p.a aVar) {
        synchronized (aVar) {
            synchronized (this) {
                this.e = aVar;
            }
        }
    }

    synchronized void a(com.bumptech.glide.load.g gVar, p<?> pVar) {
        b bVarPut = this.f3974a.put(gVar, new b(gVar, pVar, this.f3977d, this.f3975b));
        if (bVarPut != null) {
            bVarPut.a();
        }
    }

    synchronized void a(com.bumptech.glide.load.g gVar) {
        b bVarRemove = this.f3974a.remove(gVar);
        if (bVarRemove != null) {
            bVarRemove.a();
        }
    }

    synchronized p<?> b(com.bumptech.glide.load.g gVar) {
        b bVar = this.f3974a.get(gVar);
        if (bVar == null) {
            return null;
        }
        p<?> pVar = (p) bVar.get();
        if (pVar == null) {
            a(bVar);
        }
        return pVar;
    }

    void a(b bVar) {
        synchronized (this) {
            this.f3974a.remove(bVar.f3981a);
            if (bVar.f3982b && bVar.f3983c != null) {
                this.e.a(bVar.f3981a, new p<>(bVar.f3983c, true, false, bVar.f3981a, this.e));
            }
        }
    }

    void a() {
        while (!this.f) {
            try {
                a((b) this.f3977d.remove());
                InterfaceC0099a interfaceC0099a = this.g;
                if (interfaceC0099a != null) {
                    interfaceC0099a.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    static final class b extends WeakReference<p<?>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.g f3981a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f3982b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        v<?> f3983c;

        b(com.bumptech.glide.load.g gVar, p<?> pVar, ReferenceQueue<? super p<?>> referenceQueue, boolean z) {
            super(pVar, referenceQueue);
            this.f3981a = (com.bumptech.glide.load.g) com.bumptech.glide.h.j.a(gVar);
            this.f3983c = (pVar.b() && z) ? (v) com.bumptech.glide.h.j.a(pVar.a()) : null;
            this.f3982b = pVar.b();
        }

        void a() {
            this.f3983c = null;
            clear();
        }
    }
}
