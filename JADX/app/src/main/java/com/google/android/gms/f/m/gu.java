package com.google.android.gms.f.m;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class gu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static hq<String> f7314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final gt f7317d;
    private final com.google.mlkit.common.b.n e;
    private final com.google.android.gms.j.l<String> f;
    private final com.google.android.gms.j.l<String> g;
    private final String h;
    private final Map<ev, Long> i = new HashMap();
    private final Map<ev, Object> j = new HashMap();

    public gu(Context context, com.google.mlkit.common.b.n nVar, gt gtVar, final String str) {
        this.f7315b = context.getPackageName();
        this.f7316c = com.google.mlkit.common.b.c.a(context);
        this.e = nVar;
        this.f7317d = gtVar;
        this.h = str;
        this.f = com.google.mlkit.common.b.g.b().a(new Callable(str) { // from class: com.google.android.gms.f.m.gp

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f7309a;

            {
                this.f7309a = str;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.android.gms.common.internal.o.a().a(this.f7309a);
            }
        });
        com.google.mlkit.common.b.g gVarB = com.google.mlkit.common.b.g.b();
        nVar.getClass();
        this.g = gVarB.a(gq.a(nVar));
    }

    private static synchronized hq<String> a() {
        hq<String> hqVar = f7314a;
        if (hqVar != null) {
            return hqVar;
        }
        androidx.core.c.e eVarA = androidx.core.c.c.a(Resources.getSystem().getConfiguration());
        hn hnVar = new hn();
        for (int i = 0; i < eVarA.a(); i++) {
            hnVar.b(com.google.mlkit.common.b.c.a(eVarA.a(i)));
        }
        hq<String> hqVarA = hnVar.a();
        f7314a = hqVarA;
        return hqVarA;
    }

    public final void a(gs gsVar, final ev evVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.i.get(evVar) != null && jElapsedRealtime - this.i.get(evVar).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.i.put(evVar, Long.valueOf(jElapsedRealtime));
        final gv gvVarA = gsVar.a();
        final byte[] bArr = null;
        com.google.mlkit.common.b.g.a().execute(new Runnable(this, gvVarA, evVar, bArr) { // from class: com.google.android.gms.f.m.gr

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final gu f7311a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ev f7312b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final gv f7313c;

            {
                this.f7311a = this;
                this.f7313c = gvVarA;
                this.f7312b = evVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f7311a.a(this.f7313c, this.f7312b);
            }
        });
    }

    final /* synthetic */ void a(gv gvVar, ev evVar) {
        gvVar.a(evVar);
        String strA = gvVar.a();
        gd gdVar = new gd();
        gdVar.a(this.f7315b);
        gdVar.b(this.f7316c);
        gdVar.a(a());
        gdVar.b((Boolean) true);
        gdVar.d(strA);
        gdVar.c(this.f.b() ? this.f.d() : com.google.android.gms.common.internal.o.a().a(this.h));
        gdVar.e(this.g.b() ? this.g.d() : this.e.a());
        gdVar.a((Integer) 10);
        gvVar.a(gdVar);
        this.f7317d.a(gvVar);
    }
}
