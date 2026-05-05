package com.google.firebase.perf.metrics;

import com.google.firebase.perf.f.r;
import com.google.firebase.perf.f.u;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Trace f10511a;

    c(Trace trace) {
        this.f10511a = trace;
    }

    u a() {
        u.a aVarB = u.i().a(this.f10511a.a()).a(this.f10511a.c().b()).b(this.f10511a.c().a(this.f10511a.d()));
        for (a aVar : this.f10511a.b().values()) {
            aVarB.a(aVar.a(), aVar.b());
        }
        List<Trace> listE = this.f10511a.e();
        if (!listE.isEmpty()) {
            Iterator<Trace> it = listE.iterator();
            while (it.hasNext()) {
                aVarB.a(new c(it.next()).a());
            }
        }
        aVarB.b(this.f10511a.getAttributes());
        r[] rVarArrA = com.google.firebase.perf.session.a.a(this.f10511a.i());
        if (rVarArrA != null) {
            aVarB.b(Arrays.asList(rVarArrA));
        }
        return aVarB.q();
    }
}
