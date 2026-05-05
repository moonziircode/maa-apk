package com.google.firebase.perf.d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.datatransport.g;
import com.google.android.gms.j.o;
import com.google.firebase.perf.a.a;
import com.google.firebase.perf.e.b;
import com.google.firebase.perf.f.e;
import com.google.firebase.perf.f.l;
import com.google.firebase.perf.f.n;
import com.google.firebase.perf.f.p;
import com.google.firebase.perf.f.q;
import com.google.firebase.perf.f.u;
import com.google.firebase.perf.session.SessionManager;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class d implements a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10419a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d f10420b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Integer> f10421c;
    private com.google.firebase.b f;
    private com.google.firebase.perf.b g;
    private com.google.firebase.installations.d h;
    private com.google.firebase.e.b<g> i;
    private a j;
    private Context l;
    private com.google.firebase.perf.config.a m;
    private c n;
    private com.google.firebase.perf.a.a o;
    private e.a p;
    private String q;
    private String r;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ConcurrentLinkedQueue<b> f10422d = new ConcurrentLinkedQueue<>();
    private final AtomicBoolean e = new AtomicBoolean(false);
    private boolean s = false;
    private ExecutorService k = new ThreadPoolExecutor(0, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue());

    private d() {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.f10421c = concurrentHashMap;
        concurrentHashMap.put("KEY_AVAILABLE_TRACES_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", 50);
        concurrentHashMap.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", 50);
    }

    public static d a() {
        return f10420b;
    }

    public void a(com.google.firebase.b bVar, com.google.firebase.installations.d dVar, com.google.firebase.e.b<g> bVar2) {
        this.f = bVar;
        this.r = bVar.c().d();
        this.h = dVar;
        this.i = bVar2;
        this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$4aRfdxIAoM7zH9cuY5x4U8eyT08
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        Context contextA = this.f.a();
        this.l = contextA;
        this.q = contextA.getPackageName();
        this.m = com.google.firebase.perf.config.a.a();
        this.n = new c(this.l, new com.google.firebase.perf.e.e(100L, 1L, TimeUnit.MINUTES), 500L);
        this.o = com.google.firebase.perf.a.a.a();
        this.j = new a(this.i, this.m.s());
        d();
    }

    private void d() {
        this.o.a(new WeakReference<>(f10420b));
        e.a aVarF = e.f();
        this.p = aVarF;
        aVarF.a(this.f.c().b()).a(com.google.firebase.perf.f.a.c().a(this.q).b(com.google.firebase.perf.a.f10344b).c(a(this.l)));
        this.e.set(true);
        while (!this.f10422d.isEmpty()) {
            final b bVarPoll = this.f10422d.poll();
            if (bVarPoll != null) {
                this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$OKFxwPnfkzfIE9cLX44ocUzGJkQ
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(bVarPoll);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        a(bVar.f10409a, bVar.f10410b);
    }

    @Override // com.google.firebase.perf.a.a.b
    public void onUpdateAppState(com.google.firebase.perf.f.g gVar) {
        this.s = gVar == com.google.firebase.perf.f.g.FOREGROUND;
        if (b()) {
            this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$tWHR0OVOLAPncEs0s25ukg6LwAs
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        this.n.a(this.s);
    }

    public boolean b() {
        return this.e.get();
    }

    public void a(final u uVar, final com.google.firebase.perf.f.g gVar) {
        this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$2Zv7_Wj-Ing0hCAd6WPUM8RFppg
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(uVar, gVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(u uVar, com.google.firebase.perf.f.g gVar) {
        a(p.i().a(uVar), gVar);
    }

    public void a(final n nVar, final com.google.firebase.perf.f.g gVar) {
        this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$Sc21WiU9kjDpPZ3VtwA8ZsAEyaY
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(nVar, gVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(n nVar, com.google.firebase.perf.f.g gVar) {
        a(p.i().a(nVar), gVar);
    }

    public void a(final l lVar, final com.google.firebase.perf.f.g gVar) {
        this.k.execute(new Runnable() { // from class: com.google.firebase.perf.d.-$$Lambda$d$fvEhZNgZF1zAtIP19-VVdEOIiBE
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(lVar, gVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(l lVar, com.google.firebase.perf.f.g gVar) {
        a(p.i().a(lVar), gVar);
    }

    private void a(p.a aVar, com.google.firebase.perf.f.g gVar) {
        if (!b()) {
            if (a(aVar)) {
                f10419a.a("Transport is not initialized yet, %s will be queued for to be dispatched later", b(aVar));
                this.f10422d.add(new b(aVar, gVar));
                return;
            }
            return;
        }
        p pVarB = b(aVar, gVar);
        if (a(pVarB)) {
            b(pVarB);
            SessionManager.getInstance().updatePerfSessionIfExpired();
        }
    }

    private boolean a(q qVar) {
        int iIntValue = this.f10421c.get("KEY_AVAILABLE_TRACES_FOR_CACHING").intValue();
        int iIntValue2 = this.f10421c.get("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING").intValue();
        int iIntValue3 = this.f10421c.get("KEY_AVAILABLE_GAUGES_FOR_CACHING").intValue();
        if (qVar.c() && iIntValue > 0) {
            this.f10421c.put("KEY_AVAILABLE_TRACES_FOR_CACHING", Integer.valueOf(iIntValue - 1));
            return true;
        }
        if (qVar.e() && iIntValue2 > 0) {
            this.f10421c.put("KEY_AVAILABLE_NETWORK_REQUESTS_FOR_CACHING", Integer.valueOf(iIntValue2 - 1));
            return true;
        }
        if (qVar.g() && iIntValue3 > 0) {
            this.f10421c.put("KEY_AVAILABLE_GAUGES_FOR_CACHING", Integer.valueOf(iIntValue3 - 1));
            return true;
        }
        f10419a.a("%s is not allowed to cache. Cache exhausted the limit (availableTracesForCaching: %d, availableNetworkRequestsForCaching: %d, availableGaugesForCaching: %d).", b(qVar), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue3));
        return false;
    }

    private boolean a(p pVar) {
        if (!this.m.b()) {
            f10419a.b("Performance collection is not enabled, dropping %s", b((q) pVar));
            return false;
        }
        if (!pVar.b().b()) {
            f10419a.c("App Instance ID is null or empty, dropping %s", b((q) pVar));
            return false;
        }
        if (!com.google.firebase.perf.metrics.a.e.a(pVar, this.l)) {
            f10419a.c("Unable to process the PerfMetric (%s) due to missing or invalid values. See earlier log statements for additional information on the specific missing/invalid values.", b((q) pVar));
            return false;
        }
        if (this.n.a(pVar)) {
            return true;
        }
        c(pVar);
        if (pVar.c()) {
            f10419a.b("Rate Limited - %s", a(pVar.d()));
        } else if (pVar.e()) {
            f10419a.b("Rate Limited - %s", a(pVar.f()));
        }
        return false;
    }

    private void b(p pVar) {
        if (pVar.c()) {
            f10419a.b("Logging %s. In a minute, visit the Firebase console to view your data: %s", b((q) pVar), b(pVar.d()));
        } else {
            f10419a.b("Logging %s", b((q) pVar));
        }
        this.j.a(pVar);
    }

    private static String a(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionName == null ? BuildConfig.FLAVOR : packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return BuildConfig.FLAVOR;
        }
    }

    private p b(p.a aVar, com.google.firebase.perf.f.g gVar) {
        g();
        e.a aVarA = this.p.a(gVar);
        if (aVar.c()) {
            aVarA = aVarA.clone().a(e());
        }
        return aVar.a(aVarA).q();
    }

    private Map<String, String> e() {
        f();
        com.google.firebase.perf.b bVar = this.g;
        if (bVar != null) {
            return bVar.c();
        }
        return Collections.emptyMap();
    }

    private void f() {
        if (this.g == null && b()) {
            this.g = com.google.firebase.perf.b.a();
        }
    }

    private void g() {
        if (this.m.b()) {
            if (!this.p.a() || this.s) {
                String str = null;
                try {
                    str = (String) o.a(this.h.e(), 60000L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    f10419a.d("Task to retrieve Installation Id is interrupted: %s", e.getMessage());
                } catch (ExecutionException e2) {
                    f10419a.d("Unable to retrieve Installation Id: %s", e2.getMessage());
                } catch (TimeoutException e3) {
                    f10419a.d("Task to retrieve Installation Id is timed out: %s", e3.getMessage());
                }
                if (!TextUtils.isEmpty(str)) {
                    this.p.b(str);
                } else {
                    f10419a.c("Firebase Installation Id is empty, contact Firebase Support for debugging.");
                }
            }
        }
    }

    private void c(p pVar) {
        if (pVar.c()) {
            this.o.a(b.a.TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        } else if (pVar.e()) {
            this.o.a(b.a.NETWORK_TRACE_EVENT_RATE_LIMITED.toString(), 1L);
        }
    }

    private static String b(q qVar) {
        if (qVar.c()) {
            return a(qVar.d());
        }
        if (qVar.e()) {
            return a(qVar.f());
        }
        return qVar.g() ? a(qVar.h()) : "log";
    }

    private static String a(u uVar) {
        return String.format(Locale.ENGLISH, "trace metric: %s (duration: %.4fms)", uVar.a(), Double.valueOf(uVar.c() / 1000.0d));
    }

    private static String a(n nVar) {
        return String.format(Locale.ENGLISH, "network request trace: %s (responseCode: %s, responseTime: %.4fms)", nVar.a(), nVar.h() ? String.valueOf(nVar.i()) : "UNKNOWN", Double.valueOf((nVar.q() ? nVar.r() : 0L) / 1000.0d));
    }

    private static String a(l lVar) {
        return String.format(Locale.ENGLISH, "gauges (hasMetadata: %b, cpuGaugeCount: %d, memoryGaugeCount: %d)", Boolean.valueOf(lVar.b()), Integer.valueOf(lVar.d()), Integer.valueOf(lVar.e()));
    }

    private String b(u uVar) {
        String strA = uVar.a();
        if (strA.startsWith("_st_")) {
            return com.google.firebase.perf.c.b.b(this.r, this.q, strA);
        }
        return com.google.firebase.perf.c.b.a(this.r, this.q, strA);
    }
}
