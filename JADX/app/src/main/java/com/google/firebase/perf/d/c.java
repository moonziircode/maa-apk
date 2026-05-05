package com.google.firebase.perf.d;

import android.content.Context;
import com.google.firebase.perf.e.b;
import com.google.firebase.perf.e.e;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.e.j;
import com.google.firebase.perf.f.p;
import com.google.firebase.perf.f.r;
import com.google.firebase.perf.f.t;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.perf.config.a f10411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f10412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f10413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f10414d;
    private boolean e;

    public c(Context context, e eVar, long j) {
        this(eVar, j, new com.google.firebase.perf.e.a(), a(), com.google.firebase.perf.config.a.a());
        this.e = j.a(context);
    }

    static float a() {
        return new Random().nextFloat();
    }

    c(e eVar, long j, com.google.firebase.perf.e.a aVar, float f, com.google.firebase.perf.config.a aVar2) {
        this.f10413c = null;
        this.f10414d = null;
        boolean z = false;
        this.e = false;
        if (0.0f <= f && f < 1.0f) {
            z = true;
        }
        j.a(z, "Sampling bucket ID should be in range [0.0f, 1.0f).");
        this.f10412b = f;
        this.f10411a = aVar2;
        this.f10413c = new a(eVar, j, aVar, aVar2, "Trace", this.e);
        this.f10414d = new a(eVar, j, aVar, aVar2, "Network", this.e);
    }

    private boolean b() {
        return this.f10412b < this.f10411a.f();
    }

    private boolean c() {
        return this.f10412b < this.f10411a.g();
    }

    boolean a(p pVar) {
        if (pVar.c() && !b() && !a(pVar.d().h())) {
            return false;
        }
        if (pVar.e() && !c() && !a(pVar.f().s())) {
            return false;
        }
        if (!b(pVar)) {
            return true;
        }
        if (pVar.e()) {
            return this.f10414d.a(pVar);
        }
        if (pVar.c()) {
            return this.f10413c.a(pVar);
        }
        return false;
    }

    private boolean a(List<r> list) {
        return list.size() > 0 && list.get(0).a() > 0 && list.get(0).a(0) == t.GAUGES_AND_SYSTEM_EVENTS;
    }

    boolean b(p pVar) {
        return (!pVar.c() || (!(pVar.d().a().equals(b.EnumC0230b.FOREGROUND_TRACE_NAME.toString()) || pVar.d().a().equals(b.EnumC0230b.BACKGROUND_TRACE_NAME.toString())) || pVar.d().d() <= 0)) && !pVar.g();
    }

    void a(boolean z) {
        this.f10413c.a(z);
        this.f10414d.a(z);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final com.google.firebase.perf.c.a f10415a = com.google.firebase.perf.c.a.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f10416b = TimeUnit.SECONDS.toMicros(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.firebase.perf.e.a f10417c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final boolean f10418d;
        private g e;
        private e f;
        private long g;
        private long h;
        private e i;
        private e j;
        private long k;
        private long l;

        a(e eVar, long j, com.google.firebase.perf.e.a aVar, com.google.firebase.perf.config.a aVar2, String str, boolean z) {
            this.f10417c = aVar;
            this.g = j;
            this.f = eVar;
            this.h = j;
            this.e = aVar.a();
            a(aVar2, str, z);
            this.f10418d = z;
        }

        synchronized boolean a(p pVar) {
            long jMax = Math.max(0L, (long) ((this.e.a(this.f10417c.a()) * this.f.a()) / f10416b));
            this.h = Math.min(this.h + jMax, this.g);
            if (jMax > 0) {
                this.e = new g(this.e.b() + ((long) ((jMax * r2) / this.f.a())));
            }
            long j = this.h;
            if (j > 0) {
                this.h = j - 1;
                return true;
            }
            if (this.f10418d) {
                f10415a.c("Exceeded log rate limit, dropping the log.");
            }
            return false;
        }

        synchronized void a(boolean z) {
            this.f = z ? this.i : this.j;
            this.g = z ? this.k : this.l;
        }

        private void a(com.google.firebase.perf.config.a aVar, String str, boolean z) {
            long jA = a(aVar, str);
            long jB = b(aVar, str);
            e eVar = new e(jB, jA, TimeUnit.SECONDS);
            this.i = eVar;
            this.k = jB;
            if (z) {
                f10415a.a("Foreground %s logging rate:%f, burst capacity:%d", str, eVar, Long.valueOf(jB));
            }
            long jC = c(aVar, str);
            long jD = d(aVar, str);
            e eVar2 = new e(jD, jC, TimeUnit.SECONDS);
            this.j = eVar2;
            this.l = jD;
            if (z) {
                f10415a.a("Background %s logging rate:%f, capacity:%d", str, eVar2, Long.valueOf(jD));
            }
        }

        private static long a(com.google.firebase.perf.config.a aVar, String str) {
            if (str == "Trace") {
                return aVar.r();
            }
            return aVar.r();
        }

        private static long b(com.google.firebase.perf.config.a aVar, String str) {
            if (str == "Trace") {
                return aVar.n();
            }
            return aVar.p();
        }

        private static long c(com.google.firebase.perf.config.a aVar, String str) {
            if (str == "Trace") {
                return aVar.r();
            }
            return aVar.r();
        }

        private static long d(com.google.firebase.perf.config.a aVar, String str) {
            if (str == "Trace") {
                return aVar.o();
            }
            return aVar.q();
        }
    }
}
