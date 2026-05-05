package com.google.firebase.perf.metrics;

import com.google.firebase.perf.d.d;
import com.google.firebase.perf.e.j;
import com.google.firebase.perf.f.n;
import com.google.firebase.perf.f.r;
import com.google.firebase.perf.network.h;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends com.google.firebase.perf.a.b implements com.google.firebase.perf.session.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10507a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<com.google.firebase.perf.session.a> f10508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final GaugeManager f10509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f10510d;
    private final n.a e;
    private final WeakReference<com.google.firebase.perf.session.b> f;
    private String g;
    private boolean h;
    private boolean i;

    @Override // com.google.firebase.perf.session.b
    public void a(com.google.firebase.perf.session.a aVar) {
        if (aVar == null) {
            f10507a.c("Unable to add new SessionId to the Network Trace. Continuing without it.");
        } else {
            if (!g() || f()) {
                return;
            }
            this.f10508b.add(aVar);
        }
    }

    public static b a(d dVar) {
        return new b(dVar);
    }

    private b(d dVar) {
        this(dVar, com.google.firebase.perf.a.a.a(), GaugeManager.getInstance());
    }

    public b(d dVar, com.google.firebase.perf.a.a aVar, GaugeManager gaugeManager) {
        super(aVar);
        this.e = n.t();
        this.f = new WeakReference<>(this);
        this.f10510d = dVar;
        this.f10509c = gaugeManager;
        this.f10508b = Collections.synchronizedList(new ArrayList());
        registerForAppState();
    }

    public b a(String str) {
        if (str != null) {
            this.e.a(j.a(j.a(str), 2000));
        }
        return this;
    }

    public b b(String str) {
        this.g = str;
        return this;
    }

    public b c(String str) {
        n.c cVar;
        if (str != null) {
            n.c cVar2 = n.c.HTTP_METHOD_UNKNOWN;
            String upperCase = str.toUpperCase();
            upperCase.hashCode();
            switch (upperCase) {
                case "OPTIONS":
                    cVar = n.c.OPTIONS;
                    break;
                case "GET":
                    cVar = n.c.GET;
                    break;
                case "PUT":
                    cVar = n.c.PUT;
                    break;
                case "HEAD":
                    cVar = n.c.HEAD;
                    break;
                case "POST":
                    cVar = n.c.POST;
                    break;
                case "PATCH":
                    cVar = n.c.PATCH;
                    break;
                case "TRACE":
                    cVar = n.c.TRACE;
                    break;
                case "CONNECT":
                    cVar = n.c.CONNECT;
                    break;
                case "DELETE":
                    cVar = n.c.DELETE;
                    break;
                default:
                    cVar = n.c.HTTP_METHOD_UNKNOWN;
                    break;
            }
            this.e.a(cVar);
        }
        return this;
    }

    public b a(int i) {
        this.e.a(i);
        return this;
    }

    public boolean a() {
        return this.e.a();
    }

    public b a(long j) {
        this.e.a(j);
        return this;
    }

    public b b(long j) {
        com.google.firebase.perf.session.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f);
        this.e.c(j);
        a(aVarPerfSession);
        if (aVarPerfSession.d()) {
            this.f10509c.collectGaugeMetricOnce(aVarPerfSession.c());
        }
        return this;
    }

    public b c(long j) {
        this.e.d(j);
        return this;
    }

    public b d(long j) {
        this.e.e(j);
        return this;
    }

    public long b() {
        return this.e.d();
    }

    public b e(long j) {
        this.e.f(j);
        if (SessionManager.getInstance().perfSession().d()) {
            this.f10509c.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().c());
        }
        return this;
    }

    public b f(long j) {
        this.e.b(j);
        return this;
    }

    public b d(String str) {
        if (str == null) {
            this.e.b();
            return this;
        }
        if (e(str)) {
            this.e.b(str);
        } else {
            f10507a.c("The content type of the response is not a valid content-type:" + str);
        }
        return this;
    }

    public b c() {
        this.e.a(n.d.GENERIC_CLIENT_ERROR);
        return this;
    }

    public n d() {
        SessionManager.getInstance().unregisterForSessionUpdates(this.f);
        unregisterForAppState();
        r[] rVarArrA = com.google.firebase.perf.session.a.a(e());
        if (rVarArrA != null) {
            this.e.a(Arrays.asList(rVarArrA));
        }
        n nVarN = this.e.q();
        if (!h.a(this.g)) {
            f10507a.a("Dropping network request from a 'User-Agent' that is not allowed");
            return nVarN;
        }
        if (!this.h) {
            this.f10510d.a(nVarN, getAppState());
            this.h = true;
            return nVarN;
        }
        if (this.i) {
            f10507a.a("This metric has already been queued for transmission.  Please create a new HttpMetric for each request/response");
        }
        return nVarN;
    }

    private boolean f() {
        return this.e.e();
    }

    private boolean g() {
        return this.e.c();
    }

    List<com.google.firebase.perf.session.a> e() {
        List<com.google.firebase.perf.session.a> listUnmodifiableList;
        synchronized (this.f10508b) {
            ArrayList arrayList = new ArrayList();
            for (com.google.firebase.perf.session.a aVar : this.f10508b) {
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }

    private static boolean e(String str) {
        if (str.length() > 128) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt > 127) {
                return false;
            }
        }
        return true;
    }
}
