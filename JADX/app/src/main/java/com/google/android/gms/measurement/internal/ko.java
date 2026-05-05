package com.google.android.gms.measurement.internal;

import com.google.android.gms.f.j.ng;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class ko {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ku f8145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f8146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.google.android.gms.f.j.ex f8148d;
    private BitSet e;
    private BitSet f;
    private Map<Integer, Long> g;
    private Map<Integer, List<Long>> h;

    /* synthetic */ ko(ku kuVar, String str, kn knVar) {
        this.f8145a = kuVar;
        this.f8146b = str;
        this.f8147c = true;
        this.e = new BitSet();
        this.f = new BitSet();
        this.g = new androidx.b.a();
        this.h = new androidx.b.a();
    }

    final com.google.android.gms.f.j.ed a(int i) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.f.j.ec ecVarB = com.google.android.gms.f.j.ed.b();
        ecVarB.a(i);
        ecVarB.a(this.f8147c);
        com.google.android.gms.f.j.ex exVar = this.f8148d;
        if (exVar != null) {
            ecVarB.a(exVar);
        }
        com.google.android.gms.f.j.ew ewVarE = com.google.android.gms.f.j.ex.e();
        ewVarE.b(jy.a(this.e));
        ewVarE.d(jy.a(this.f));
        Map<Integer, Long> map = this.g;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            Iterator<Integer> it = this.g.keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = it.next().intValue();
                Long l = this.g.get(Integer.valueOf(iIntValue));
                if (l != null) {
                    com.google.android.gms.f.j.ee eeVarC = com.google.android.gms.f.j.ef.c();
                    eeVarC.a(iIntValue);
                    eeVarC.a(l.longValue());
                    arrayList2.add(eeVarC.v());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            ewVarE.a(arrayList);
        }
        Map<Integer, List<Long>> map2 = this.h;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num : this.h.keySet()) {
                com.google.android.gms.f.j.ey eyVarC = com.google.android.gms.f.j.ez.c();
                eyVarC.a(num.intValue());
                List<Long> list = this.h.get(num);
                if (list != null) {
                    Collections.sort(list);
                    eyVarC.a(list);
                }
                arrayList3.add((com.google.android.gms.f.j.ez) eyVarC.v());
            }
            listEmptyList = arrayList3;
        }
        ewVarE.c(listEmptyList);
        ecVarB.a(ewVarE);
        return (com.google.android.gms.f.j.ed) ecVarB.v();
    }

    final void a(ks ksVar) {
        int iA = ksVar.a();
        Boolean bool = ksVar.f8156d;
        if (bool != null) {
            this.f.set(iA, bool.booleanValue());
        }
        Boolean bool2 = ksVar.e;
        if (bool2 != null) {
            this.e.set(iA, bool2.booleanValue());
        }
        if (ksVar.f != null) {
            Map<Integer, Long> map = this.g;
            Integer numValueOf = Integer.valueOf(iA);
            Long l = map.get(numValueOf);
            long jLongValue = ksVar.f.longValue() / 1000;
            if (l == null || jLongValue > l.longValue()) {
                this.g.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (ksVar.g != null) {
            Map<Integer, List<Long>> map2 = this.h;
            Integer numValueOf2 = Integer.valueOf(iA);
            List<Long> arrayList = map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.h.put(numValueOf2, arrayList);
            }
            if (ksVar.c()) {
                arrayList.clear();
            }
            ng.c();
            if (this.f8145a.s.f().e(this.f8146b, da.Y) && ksVar.b()) {
                arrayList.clear();
            }
            ng.c();
            if (!this.f8145a.s.f().e(this.f8146b, da.Y)) {
                arrayList.add(Long.valueOf(ksVar.g.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(ksVar.g.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* synthetic */ ko(ku kuVar, String str, com.google.android.gms.f.j.ex exVar, BitSet bitSet, BitSet bitSet2, Map map, Map map2, kn knVar) {
        this.f8145a = kuVar;
        this.f8146b = str;
        this.e = bitSet;
        this.f = bitSet2;
        this.g = map;
        this.h = new androidx.b.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.h.put(num, arrayList);
        }
        this.f8147c = false;
        this.f8148d = exVar;
    }
}
