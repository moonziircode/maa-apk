package com.google.firebase.perf.d;

import com.google.android.datatransport.e;
import com.google.android.datatransport.f;
import com.google.android.datatransport.g;
import com.google.firebase.perf.f.p;

/* JADX INFO: loaded from: classes2.dex */
final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10405a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10406b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.e.b<g> f10407c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f<p> f10408d;

    a(com.google.firebase.e.b<g> bVar, String str) {
        this.f10406b = str;
        this.f10407c = bVar;
    }

    public void a(p pVar) {
        if (!a()) {
            f10405a.c("Unable to dispatch event because Flg Transport is not available");
        } else {
            this.f10408d.a(com.google.android.datatransport.c.a(pVar));
        }
    }

    private boolean a() {
        if (this.f10408d == null) {
            g gVar = this.f10407c.get();
            if (gVar != null) {
                this.f10408d = gVar.a(this.f10406b, p.class, com.google.android.datatransport.b.a("proto"), new e() { // from class: com.google.firebase.perf.d.-$$Lambda$Tj1hi9eWz2k-47UWSFPf0r5ueo0
                    @Override // com.google.android.datatransport.e
                    public final Object apply(Object obj) {
                        return ((p) obj).x();
                    }
                });
            } else {
                f10405a.c("Flg TransportFactory is not available at the moment");
            }
        }
        return this.f10408d != null;
    }
}
