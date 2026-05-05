package com.google.c.f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p[] f9360a = new p[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p[] f9361b;

    public j(Map<com.google.c.e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(com.google.c.e.POSSIBLE_FORMATS);
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(com.google.c.a.EAN_13)) {
                arrayList.add(new e());
            } else if (collection.contains(com.google.c.a.UPC_A)) {
                arrayList.add(new l());
            }
            if (collection.contains(com.google.c.a.EAN_8)) {
                arrayList.add(new f());
            }
            if (collection.contains(com.google.c.a.UPC_E)) {
                arrayList.add(new q());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new e());
            arrayList.add(new f());
            arrayList.add(new q());
        }
        this.f9361b = (p[]) arrayList.toArray(f9360a);
    }

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k {
        int[] iArrA = p.a(aVar);
        for (p pVar : this.f9361b) {
            try {
                com.google.c.o oVarA = pVar.a(i, aVar, iArrA, map);
                boolean z = oVarA.d() == com.google.c.a.EAN_13 && oVarA.a().charAt(0) == '0';
                Collection collection = map == null ? null : (Collection) map.get(com.google.c.e.POSSIBLE_FORMATS);
                boolean z2 = collection == null || collection.contains(com.google.c.a.UPC_A);
                if (!z || !z2) {
                    return oVarA;
                }
                com.google.c.o oVar = new com.google.c.o(oVarA.a().substring(1), oVarA.b(), oVarA.c(), com.google.c.a.UPC_A);
                oVar.a(oVarA.e());
                return oVar;
            } catch (com.google.c.n unused) {
            }
        }
        throw com.google.c.k.a();
    }

    @Override // com.google.c.f.k, com.google.c.m
    public void a() {
        for (p pVar : this.f9361b) {
            pVar.a();
        }
    }
}
