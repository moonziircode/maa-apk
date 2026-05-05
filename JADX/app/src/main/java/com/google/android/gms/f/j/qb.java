package com.google.android.gms.f.j;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class qb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TreeMap<Integer, p> f6289a = new TreeMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap<Integer, p> f6290b = new TreeMap<>();

    private static final int a(et etVar, p pVar, q qVar) {
        q qVarA = pVar.a(etVar, Collections.singletonList(qVar));
        if (qVarA instanceof i) {
            return fu.b(qVarA.e().doubleValue());
        }
        return -1;
    }

    public final void a(et etVar, c cVar) {
        jy jyVar = new jy(cVar);
        for (Integer num : this.f6289a.keySet()) {
            b bVarClone = cVar.b().clone();
            int iA = a(etVar, this.f6289a.get(num), jyVar);
            if (iA == 2 || iA == -1) {
                cVar.b(bVarClone);
            }
        }
        Iterator<Integer> it = this.f6290b.keySet().iterator();
        while (it.hasNext()) {
            a(etVar, this.f6290b.get(it.next()), jyVar);
        }
    }

    public final void a(String str, int i, p pVar, String str2) {
        TreeMap<Integer, p> treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f6290b;
        } else {
            if (!"edit".equals(str2)) {
                String strValueOf = String.valueOf(str2);
                throw new IllegalStateException(strValueOf.length() != 0 ? "Unknown callback type: ".concat(strValueOf) : new String("Unknown callback type: "));
            }
            treeMap = this.f6289a;
        }
        if (treeMap.containsKey(Integer.valueOf(i))) {
            i = treeMap.lastKey().intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i), pVar);
    }
}
