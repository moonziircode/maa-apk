package com.a.a;

import android.net.TrafficStats;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class i extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BlockingQueue<n<?>> f3630a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f3631b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3632c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f3633d;
    private volatile boolean e = false;

    public i(BlockingQueue<n<?>> blockingQueue, h hVar, b bVar, q qVar) {
        this.f3630a = blockingQueue;
        this.f3631b = hVar;
        this.f3632c = bVar;
        this.f3633d = qVar;
    }

    public void a() {
        this.e = true;
        interrupt();
    }

    private void b(n<?> nVar) {
        if (Build.VERSION.SDK_INT >= 14) {
            TrafficStats.setThreadStatsTag(nVar.getTrafficStatsTag());
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                b();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                v.c("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    private void b() throws InterruptedException {
        a(this.f3630a.take());
    }

    void a(n<?> nVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        nVar.sendEvent(3);
        try {
            try {
                nVar.addMarker("network-queue-take");
            } catch (u e) {
                e.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                a(nVar, e);
                nVar.notifyListenerResponseNotUsable();
            } catch (Exception e2) {
                v.a(e2, "Unhandled exception %s", e2.toString());
                u uVar = new u(e2);
                uVar.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.f3633d.a(nVar, uVar);
                nVar.notifyListenerResponseNotUsable();
            }
            if (nVar.isCanceled()) {
                nVar.finish("network-discard-cancelled");
                nVar.notifyListenerResponseNotUsable();
                return;
            }
            b(nVar);
            k kVarA = this.f3631b.a(nVar);
            nVar.addMarker("network-http-complete");
            if (kVarA.e && nVar.hasHadResponseDelivered()) {
                nVar.finish("not-modified");
                nVar.notifyListenerResponseNotUsable();
                return;
            }
            p<?> networkResponse = nVar.parseNetworkResponse(kVarA);
            nVar.addMarker("network-parse-complete");
            if (nVar.shouldCache() && networkResponse.f3650b != null) {
                this.f3632c.a(nVar.getCacheKey(), networkResponse.f3650b);
                nVar.addMarker("network-cache-written");
            }
            nVar.markDelivered();
            this.f3633d.a(nVar, networkResponse);
            nVar.notifyListenerResponseReceived(networkResponse);
        } finally {
            nVar.sendEvent(4);
        }
    }

    private void a(n<?> nVar, u uVar) {
        this.f3633d.a(nVar, nVar.parseNetworkError(uVar));
    }
}
