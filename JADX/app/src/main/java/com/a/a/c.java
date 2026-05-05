package com.a.a;

import android.os.Process;
import com.a.a.b;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class c extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f3612a = v.f3656b;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BlockingQueue<n<?>> f3613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final BlockingQueue<n<?>> f3614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f3615d;
    private final q e;
    private volatile boolean f = false;
    private final w g;

    public c(BlockingQueue<n<?>> blockingQueue, BlockingQueue<n<?>> blockingQueue2, b bVar, q qVar) {
        this.f3613b = blockingQueue;
        this.f3614c = blockingQueue2;
        this.f3615d = bVar;
        this.e = qVar;
        this.g = new w(this, blockingQueue2, qVar);
    }

    public void a() {
        this.f = true;
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (f3612a) {
            v.a("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.f3615d.a();
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.f) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v.c("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f3613b.take());
    }

    void a(final n<?> nVar) throws InterruptedException {
        nVar.addMarker("cache-queue-take");
        nVar.sendEvent(1);
        try {
            if (nVar.isCanceled()) {
                nVar.finish("cache-discard-canceled");
                return;
            }
            b.a aVarA = this.f3615d.a(nVar.getCacheKey());
            if (aVarA == null) {
                nVar.addMarker("cache-miss");
                if (!this.g.b(nVar)) {
                    this.f3614c.put(nVar);
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (aVarA.a(jCurrentTimeMillis)) {
                nVar.addMarker("cache-hit-expired");
                nVar.setCacheEntry(aVarA);
                if (!this.g.b(nVar)) {
                    this.f3614c.put(nVar);
                }
                return;
            }
            nVar.addMarker("cache-hit");
            p<?> networkResponse = nVar.parseNetworkResponse(new k(aVarA.f3608a, aVarA.g));
            nVar.addMarker("cache-hit-parsed");
            if (!networkResponse.a()) {
                nVar.addMarker("cache-parsing-failed");
                this.f3615d.a(nVar.getCacheKey(), true);
                nVar.setCacheEntry(null);
                if (!this.g.b(nVar)) {
                    this.f3614c.put(nVar);
                }
                return;
            }
            if (aVarA.b(jCurrentTimeMillis)) {
                nVar.addMarker("cache-hit-refresh-needed");
                nVar.setCacheEntry(aVarA);
                networkResponse.f3652d = true;
                if (this.g.b(nVar)) {
                    this.e.a(nVar, networkResponse);
                } else {
                    this.e.a(nVar, networkResponse, new Runnable() { // from class: com.a.a.c.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                c.this.f3614c.put(nVar);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    });
                }
            } else {
                this.e.a(nVar, networkResponse);
            }
        } finally {
            nVar.sendEvent(2);
        }
    }
}
