package com.google.c.f;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class i extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k[] f9358a = new k[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k[] f9359b;

    public i(Map<com.google.c.e, ?> map) {
        Collection collection = map == null ? null : (Collection) map.get(com.google.c.e.POSSIBLE_FORMATS);
        boolean z = (map == null || map.get(com.google.c.e.ASSUME_CODE_39_CHECK_DIGIT) == null) ? false : true;
        ArrayList arrayList = new ArrayList();
        if (collection != null) {
            if (collection.contains(com.google.c.a.EAN_13) || collection.contains(com.google.c.a.UPC_A) || collection.contains(com.google.c.a.EAN_8) || collection.contains(com.google.c.a.UPC_E)) {
                arrayList.add(new j(map));
            }
            if (collection.contains(com.google.c.a.CODE_39)) {
                arrayList.add(new c(z));
            }
            if (collection.contains(com.google.c.a.CODE_93)) {
                arrayList.add(new d());
            }
            if (collection.contains(com.google.c.a.CODE_128)) {
                arrayList.add(new b());
            }
            if (collection.contains(com.google.c.a.ITF)) {
                arrayList.add(new h());
            }
            if (collection.contains(com.google.c.a.CODABAR)) {
                arrayList.add(new a());
            }
            if (collection.contains(com.google.c.a.RSS_14)) {
                arrayList.add(new com.google.c.f.a.e());
            }
            if (collection.contains(com.google.c.a.RSS_EXPANDED)) {
                arrayList.add(new com.google.c.f.a.a.d());
            }
        }
        if (arrayList.isEmpty()) {
            arrayList.add(new j(map));
            arrayList.add(new c());
            arrayList.add(new a());
            arrayList.add(new d());
            arrayList.add(new b());
            arrayList.add(new h());
            arrayList.add(new com.google.c.f.a.e());
            arrayList.add(new com.google.c.f.a.a.d());
        }
        this.f9359b = (k[]) arrayList.toArray(f9358a);
    }

    @Override // com.google.c.f.k
    public com.google.c.o a(int i, com.google.c.c.a aVar, Map<com.google.c.e, ?> map) throws com.google.c.k {
        for (k kVar : this.f9359b) {
            try {
                return kVar.a(i, aVar, map);
            } catch (com.google.c.n unused) {
            }
        }
        throw com.google.c.k.a();
    }

    @Override // com.google.c.f.k, com.google.c.m
    public void a() {
        for (k kVar : this.f9359b) {
            kVar.a();
        }
    }
}
