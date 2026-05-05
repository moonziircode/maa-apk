package com.google.android.gms.f.l;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class kp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static be<String> f6873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f6875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ko f6876d;
    private final com.google.mlkit.common.b.n e;
    private final com.google.android.gms.j.l<String> f;
    private final com.google.android.gms.j.l<String> g;
    private final String h;
    private final Map<ih, Long> i = new HashMap();
    private final Map<ih, bi<Object, Long>> j = new HashMap();

    public kp(Context context, com.google.mlkit.common.b.n nVar, ko koVar, final String str) {
        this.f6874b = context.getPackageName();
        this.f6875c = com.google.mlkit.common.b.c.a(context);
        this.e = nVar;
        this.f6876d = koVar;
        this.h = str;
        this.f = com.google.mlkit.common.b.g.b().a(new Callable(str) { // from class: com.google.android.gms.f.l.ki

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f6864a;

            {
                this.f6864a = str;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.google.android.gms.common.internal.o.a().a(this.f6864a);
            }
        });
        com.google.mlkit.common.b.g gVarB = com.google.mlkit.common.b.g.b();
        nVar.getClass();
        this.g = gVarB.a(kj.a(nVar));
    }

    static long a(List<Long> list, double d2) {
        return list.get(Math.max(((int) Math.ceil((d2 / 100.0d) * ((double) list.size()))) - 1, 0)).longValue();
    }

    private static synchronized be<String> a() {
        be<String> beVar = f6873a;
        if (beVar != null) {
            return beVar;
        }
        androidx.core.c.e eVarA = androidx.core.c.c.a(Resources.getSystem().getConfiguration());
        ba baVar = new ba();
        for (int i = 0; i < eVarA.a(); i++) {
            baVar.c(com.google.mlkit.common.b.c.a(eVarA.a(i)));
        }
        be<String> beVarA = baVar.a();
        f6873a = beVarA;
        return beVarA;
    }

    private final boolean a(ih ihVar, long j, long j2) {
        return this.i.get(ihVar) == null || j - this.i.get(ihVar).longValue() > TimeUnit.SECONDS.toMillis(30L);
    }

    public final void a(kn knVar, ih ihVar) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(ihVar, jElapsedRealtime, 30L)) {
            this.i.put(ihVar, Long.valueOf(jElapsedRealtime));
            a(knVar.a(), ihVar);
        }
    }

    public final void a(final kq kqVar, final ih ihVar) {
        final byte[] bArr = null;
        com.google.mlkit.common.b.g.a().execute(new Runnable(this, kqVar, ihVar, bArr) { // from class: com.google.android.gms.f.l.kk

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final kp f6866a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final ih f6867b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final kq f6868c;

            {
                this.f6866a = this;
                this.f6868c = kqVar;
                this.f6867b = ihVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f6866a.b(this.f6868c, this.f6867b);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K> void a(K k, long j, ih ihVar, km<K> kmVar) {
        if (!this.j.containsKey(ihVar)) {
            this.j.put(ihVar, aj.g());
        }
        bi<Object, Long> biVar = this.j.get(ihVar);
        biVar.a(k, Long.valueOf(j));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(ihVar, jElapsedRealtime, 30L)) {
            this.i.put(ihVar, Long.valueOf(jElapsedRealtime));
            for (Object obj : biVar.e()) {
                List<Long> listA = biVar.a(obj);
                Collections.sort(listA);
                hs hsVar = new hs();
                Iterator<Long> it = listA.iterator();
                long jLongValue = 0;
                while (it.hasNext()) {
                    jLongValue += it.next().longValue();
                }
                hsVar.c(Long.valueOf(jLongValue / ((long) listA.size())));
                hsVar.a(Long.valueOf(a(listA, 100.0d)));
                hsVar.f(Long.valueOf(a(listA, 75.0d)));
                hsVar.e(Long.valueOf(a(listA, 50.0d)));
                hsVar.d(Long.valueOf(a(listA, 25.0d)));
                hsVar.b(Long.valueOf(a(listA, 0.0d)));
                a(kmVar.a(obj, biVar.a(obj).size(), hsVar.a()), ihVar);
            }
            this.j.remove(ihVar);
        }
    }

    final /* synthetic */ void b(kq kqVar, ih ihVar) {
        kqVar.a(ihVar);
        String strA = kqVar.a();
        ju juVar = new ju();
        juVar.a(this.f6874b);
        juVar.b(this.f6875c);
        juVar.a(a());
        juVar.b((Boolean) true);
        juVar.d(strA);
        juVar.c(this.f.b() ? this.f.d() : com.google.android.gms.common.internal.o.a().a(this.h));
        juVar.e(this.g.b() ? this.g.d() : this.e.a());
        juVar.a((Integer) 10);
        kqVar.a(juVar);
        this.f6876d.a(kqVar);
    }
}
