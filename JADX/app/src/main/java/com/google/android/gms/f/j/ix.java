package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ix extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f6060c;

    public ix(c cVar) {
        super("internal.eventLogger");
        this.f6060c = cVar;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        fu.a(this.f6064a, 3, list);
        String strF = etVar.a(list.get(0)).f();
        long jA = (long) fu.a(etVar.a(list.get(1)).e().doubleValue());
        q qVarA = etVar.a(list.get(2));
        this.f6060c.a(strF, jA, qVarA instanceof n ? fu.a((n) qVarA) : new HashMap<>());
        return q.f;
    }
}
