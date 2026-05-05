package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class pu extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f6282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f6283d;
    final /* synthetic */ pv e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(pv pvVar, boolean z, boolean z2) {
        super("log");
        this.e = pvVar;
        this.f6282c = z;
        this.f6283d = z2;
    }

    @Override // com.google.android.gms.f.j.j
    public final q a(et etVar, List<q> list) {
        fu.b("log", 1, list);
        if (list.size() == 1) {
            this.e.f6284c.a(3, etVar.a(list.get(0)).f(), Collections.emptyList(), this.f6282c, this.f6283d);
            return f;
        }
        int iB = fu.b(etVar.a(list.get(0)).e().doubleValue());
        int i = iB != 2 ? iB != 3 ? iB != 5 ? iB != 6 ? 3 : 2 : 5 : 1 : 4;
        String strF = etVar.a(list.get(1)).f();
        if (list.size() == 2) {
            this.e.f6284c.a(i, strF, Collections.emptyList(), this.f6282c, this.f6283d);
            return f;
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 2; i2 < Math.min(list.size(), 5); i2++) {
            arrayList.add(etVar.a(list.get(i2)).f());
        }
        this.e.f6284c.a(i, strF, arrayList, this.f6282c, this.f6283d);
        return f;
    }
}
