package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class px extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qb f6286c;

    public px(qb qbVar) {
        super("internal.registerCallback");
        this.f6286c = qbVar;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        fu.a(this.f6064a, 3, list);
        String strF = etVar.a(list.get(0)).f();
        q qVarA = etVar.a(list.get(1));
        if (!(qVarA instanceof p)) {
            throw new IllegalArgumentException("Invalid callback type");
        }
        q qVarA2 = etVar.a(list.get(2));
        if (!(qVarA2 instanceof n)) {
            throw new IllegalArgumentException("Invalid callback params");
        }
        n nVar = (n) qVarA2;
        if (!nVar.c("type")) {
            throw new IllegalArgumentException("Undefined rule type");
        }
        this.f6286c.a(strF, nVar.c("priority") ? fu.b(nVar.a("priority").e().doubleValue()) : com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS, (p) qVarA, nVar.a("type").f());
        return q.f;
    }
}
