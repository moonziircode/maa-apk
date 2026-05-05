package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.e.f;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.e.j;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10547b = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f10548c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentLinkedQueue<com.google.firebase.perf.f.c> f10549a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ScheduledExecutorService f10550d;
    private final Runtime e;
    private ScheduledFuture f;
    private long g;

    public static boolean a(long j) {
        return j <= 0;
    }

    private c() {
        this(Executors.newSingleThreadScheduledExecutor(), Runtime.getRuntime());
    }

    c(ScheduledExecutorService scheduledExecutorService, Runtime runtime) {
        this.f = null;
        this.g = -1L;
        this.f10550d = scheduledExecutorService;
        this.f10549a = new ConcurrentLinkedQueue<>();
        this.e = runtime;
    }

    public static c a() {
        return f10548c;
    }

    public void a(long j, g gVar) {
        if (a(j)) {
            return;
        }
        if (this.f == null) {
            b(j, gVar);
        } else if (this.g != j) {
            b();
            b(j, gVar);
        }
    }

    public void b() {
        ScheduledFuture scheduledFuture = this.f;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.f = null;
        this.g = -1L;
    }

    public void a(g gVar) {
        b(gVar);
    }

    private synchronized void b(long j, final g gVar) {
        this.g = j;
        try {
            this.f = this.f10550d.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$c$9D2U4TiEEdmNPdkvOm64J_-mDSA
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e(gVar);
                }
            }, 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            f10547b.c("Unable to start collecting Memory Metrics: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(g gVar) {
        com.google.firebase.perf.f.c cVarC = c(gVar);
        if (cVarC != null) {
            this.f10549a.add(cVarC);
        }
    }

    private synchronized void b(final g gVar) {
        try {
            this.f10550d.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$c$OTZUlYbXhpBwIq3JVHftNVedZpY
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(gVar);
                }
            }, 0L, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            f10547b.c("Unable to collect Memory Metric: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(g gVar) {
        com.google.firebase.perf.f.c cVarC = c(gVar);
        if (cVarC != null) {
            this.f10549a.add(cVarC);
        }
    }

    private com.google.firebase.perf.f.c c(g gVar) {
        if (gVar == null) {
            return null;
        }
        return com.google.firebase.perf.f.c.a().a(gVar.d()).a(c()).q();
    }

    private int c() {
        return j.a(f.BYTES.a(this.e.totalMemory() - this.e.freeMemory()));
    }
}
