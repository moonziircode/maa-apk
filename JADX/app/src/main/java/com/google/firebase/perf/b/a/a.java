package com.google.firebase.perf.b.a;

import com.google.android.datatransport.g;
import com.google.firebase.installations.d;
import com.google.firebase.perf.b.b.c;
import com.google.firebase.perf.b.b.e;
import com.google.firebase.perf.b.b.f;
import com.google.firebase.perf.b.b.h;
import com.google.firebase.perf.config.RemoteConfigManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import com.google.firebase.remoteconfig.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private javax.a.a<com.google.firebase.b> f10354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private javax.a.a<com.google.firebase.e.b<i>> f10355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private javax.a.a<d> f10356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private javax.a.a<com.google.firebase.e.b<g>> f10357d;
    private javax.a.a<RemoteConfigManager> e;
    private javax.a.a<com.google.firebase.perf.config.a> f;
    private javax.a.a<GaugeManager> g;
    private javax.a.a<com.google.firebase.perf.b> h;

    private a(com.google.firebase.perf.b.b.a aVar) {
        a(aVar);
    }

    public static C0228a a() {
        return new C0228a();
    }

    private void a(com.google.firebase.perf.b.b.a aVar) {
        this.f10354a = c.a(aVar);
        this.f10355b = f.a(aVar);
        this.f10356c = com.google.firebase.perf.b.b.d.a(aVar);
        this.f10357d = h.a(aVar);
        this.e = com.google.firebase.perf.b.b.g.a(aVar);
        this.f = com.google.firebase.perf.b.b.b.a(aVar);
        e eVarA = e.a(aVar);
        this.g = eVarA;
        this.h = a.b.a.a(com.google.firebase.perf.d.a(this.f10354a, this.f10355b, this.f10356c, this.f10357d, this.e, this.f, eVarA));
    }

    @Override // com.google.firebase.perf.b.a.b
    public com.google.firebase.perf.b b() {
        return this.h.d();
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.b.a.a$a, reason: collision with other inner class name */
    public static final class C0228a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.google.firebase.perf.b.b.a f10358a;

        private C0228a() {
        }

        public C0228a a(com.google.firebase.perf.b.b.a aVar) {
            this.f10358a = (com.google.firebase.perf.b.b.a) a.b.d.a(aVar);
            return this;
        }

        public b a() {
            a.b.d.a(this.f10358a, (Class<com.google.firebase.perf.b.b.a>) com.google.firebase.perf.b.b.a.class);
            return new a(this.f10358a);
        }
    }
}
