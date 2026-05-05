package com.google.android.gms.f.j;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class pv extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pt f6284c;

    public pv(pt ptVar) {
        super("internal.logger");
        this.f6284c = ptVar;
        this.f6065b.put("log", new pu(this, false, true));
        this.f6065b.put("silent", new oc(this, "silent"));
        ((j) this.f6065b.get("silent")).a("log", new pu(this, true, true));
        this.f6065b.put("unmonitored", new pd(this, "unmonitored"));
        ((j) this.f6065b.get("unmonitored")).a("log", new pu(this, false, false));
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        return q.f;
    }
}
