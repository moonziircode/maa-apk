package com.google.android.gms.f.j;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k {
    public static q a(m mVar, q qVar, et etVar, List<q> list) {
        if (mVar.c(qVar.f())) {
            q qVarA = mVar.a(qVar.f());
            if (qVarA instanceof j) {
                return ((j) qVarA).a(etVar, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", qVar.f()));
        }
        if (!"hasOwnProperty".equals(qVar.f())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", qVar.f()));
        }
        fu.a("hasOwnProperty", 1, list);
        return mVar.c(etVar.a(list.get(0)).f()) ? q.k : q.l;
    }

    public static Iterator<q> a(Map<String, q> map) {
        return new l(map.keySet().iterator());
    }
}
