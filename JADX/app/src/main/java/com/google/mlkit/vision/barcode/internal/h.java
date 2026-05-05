package com.google.mlkit.vision.barcode.internal;

import android.os.SystemClock;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.l.ba;
import com.google.android.gms.f.l.dc;
import com.google.android.gms.f.l.dd;
import com.google.android.gms.f.l.df;
import com.google.android.gms.f.l.ht;
import com.google.android.gms.f.l.ia;
import com.google.android.gms.f.l.ig;
import com.google.android.gms.f.l.ih;
import com.google.android.gms.f.l.ik;
import com.google.android.gms.f.l.iu;
import com.google.android.gms.f.l.km;
import com.google.android.gms.f.l.kn;
import com.google.android.gms.f.l.kp;
import com.google.android.gms.f.l.kq;
import com.google.android.gms.f.l.la;
import com.google.android.gms.f.l.lb;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends com.google.mlkit.common.b.f<List<com.google.mlkit.vision.barcode.a>, com.google.mlkit.vision.common.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.mlkit.vision.barcode.c f10909d;
    private final i e;
    private final kp f;
    private final com.google.mlkit.vision.common.internal.a g;
    private boolean h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final com.google.mlkit.vision.common.internal.e f10908c = com.google.mlkit.vision.common.internal.e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static boolean f10907b = true;

    public h(com.google.mlkit.common.b.i iVar, com.google.mlkit.vision.barcode.c cVar, i iVar2) {
        kp kpVarA = la.a(a.a());
        this.g = new com.google.mlkit.vision.common.internal.a();
        q.a(iVar, "MlKitContext can not be null");
        q.a(cVar, "BarcodeScannerOptions can not be null");
        this.f10909d = cVar;
        this.e = iVar2;
        this.f = kpVarA;
    }

    private final void a(final ig igVar, long j, final com.google.mlkit.vision.common.a aVar, List<com.google.mlkit.vision.barcode.a> list) {
        final ba baVar = new ba();
        final ba baVar2 = new ba();
        if (list != null) {
            for (com.google.mlkit.vision.barcode.a aVar2 : list) {
                baVar.c(a.a(aVar2.b()));
                baVar2.c(a.b(aVar2.c()));
            }
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        this.f.a(new kn(this, jElapsedRealtime, igVar, baVar, baVar2, aVar) { // from class: com.google.mlkit.vision.barcode.internal.f

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f10902a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final long f10903b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final ig f10904c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final ba f10905d;
            private final ba e;
            private final com.google.mlkit.vision.common.a f;

            {
                this.f10902a = this;
                this.f10903b = jElapsedRealtime;
                this.f10904c = igVar;
                this.f10905d = baVar;
                this.e = baVar2;
                this.f = aVar;
            }

            @Override // com.google.android.gms.f.l.kn
            public final kq a() {
                return this.f10902a.a(this.f10903b, this.f10904c, this.f10905d, this.e, this.f);
            }
        }, ih.ON_DEVICE_BARCODE_DETECT);
        dd ddVar = new dd();
        ddVar.a(igVar);
        ddVar.a(Boolean.valueOf(f10907b));
        com.google.mlkit.vision.common.internal.e eVar = f10908c;
        ddVar.a(lb.a(eVar.b(aVar), eVar.c(aVar)));
        ddVar.a(a.a(this.f10909d));
        ddVar.a(baVar.a());
        ddVar.b(baVar2.a());
        this.f.a(ddVar.a(), jElapsedRealtime, ih.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, new km(this) { // from class: com.google.mlkit.vision.barcode.internal.g

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final h f10906a;

            {
                this.f10906a = this;
            }

            @Override // com.google.android.gms.f.l.km
            public final kq a(Object obj, int i, ht htVar) {
                return this.f10906a.a((df) obj, i, htVar);
            }
        });
    }

    final /* synthetic */ kq a(long j, ig igVar, ba baVar, ba baVar2, com.google.mlkit.vision.common.a aVar) {
        iu iuVar = new iu();
        ia iaVar = new ia();
        iaVar.a(Long.valueOf(j));
        iaVar.a(igVar);
        iaVar.a(Boolean.valueOf(f10907b));
        iaVar.b((Boolean) true);
        iaVar.c((Boolean) true);
        iuVar.a(iaVar.a());
        iuVar.a(a.a(this.f10909d));
        iuVar.a(baVar.a());
        iuVar.b(baVar2.a());
        iuVar.a(lb.a(aVar.h(), f10908c.c(aVar)));
        ik ikVar = new ik();
        ikVar.a(Boolean.valueOf(this.h));
        ikVar.a(iuVar.a());
        return kq.a(ikVar);
    }

    final /* synthetic */ kq a(df dfVar, int i, ht htVar) {
        ik ikVar = new ik();
        ikVar.a(Boolean.valueOf(this.h));
        dc dcVar = new dc();
        dcVar.a(Integer.valueOf(i));
        dcVar.a(dfVar);
        dcVar.a(htVar);
        ikVar.a(dcVar.a());
        return kq.a(ikVar);
    }

    @Override // com.google.mlkit.common.b.f
    public final synchronized List<com.google.mlkit.vision.barcode.a> a(com.google.mlkit.vision.common.a aVar) throws com.google.mlkit.common.a {
        List<com.google.mlkit.vision.barcode.a> listA;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.g.a(aVar);
        try {
            listA = this.e.a(aVar);
            a(ig.NO_ERROR, jElapsedRealtime, aVar, listA);
            f10907b = false;
        } catch (com.google.mlkit.common.a e) {
            a(e.a() == 14 ? ig.MODEL_NOT_DOWNLOADED : ig.UNKNOWN_ERROR, jElapsedRealtime, aVar, (List<com.google.mlkit.vision.barcode.a>) null);
            throw e;
        }
        return listA;
    }

    @Override // com.google.mlkit.common.b.k
    public final synchronized void b() throws com.google.mlkit.common.a {
        this.h = this.e.a();
    }

    @Override // com.google.mlkit.common.b.k
    public final synchronized void c() {
        this.e.b();
        f10907b = true;
    }
}
