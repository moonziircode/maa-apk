package com.google.android.gms.f.j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map<String, x> f6299a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final al f6300b = new al();

    public y() {
        a(new w());
        a(new z());
        a(new aa());
        a(new ae());
        a(new aj());
        a(new ak());
        a(new am());
    }

    public final q a(et etVar, q qVar) {
        fu.a(etVar);
        if (!(qVar instanceof r)) {
            return qVar;
        }
        r rVar = (r) qVar;
        ArrayList<q> arrayListB = rVar.b();
        String strA = rVar.a();
        return (this.f6299a.containsKey(strA) ? this.f6299a.get(strA) : this.f6300b).a(strA, etVar, arrayListB);
    }

    final void a(x xVar) {
        Iterator<an> it = xVar.f6298a.iterator();
        while (it.hasNext()) {
            this.f6299a.put(it.next().a().toString(), xVar);
        }
    }
}
