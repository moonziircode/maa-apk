package com.journeyapps.barcodescanner;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class i implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Collection<com.google.c.a> f11042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<com.google.c.e, ?> f11043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11045d;

    public i() {
    }

    public i(Collection<com.google.c.a> collection, Map<com.google.c.e, ?> map, String str, int i) {
        this.f11042a = collection;
        this.f11043b = map;
        this.f11044c = str;
        this.f11045d = i;
    }

    @Override // com.journeyapps.barcodescanner.f
    public e a(Map<com.google.c.e, ?> map) {
        EnumMap enumMap = new EnumMap(com.google.c.e.class);
        enumMap.putAll(map);
        Map<com.google.c.e, ?> map2 = this.f11043b;
        if (map2 != null) {
            enumMap.putAll(map2);
        }
        if (this.f11042a != null) {
            enumMap.put(com.google.c.e.POSSIBLE_FORMATS, this.f11042a);
        }
        if (this.f11044c != null) {
            enumMap.put(com.google.c.e.CHARACTER_SET, this.f11044c);
        }
        com.google.c.j jVar = new com.google.c.j();
        jVar.a(enumMap);
        int i = this.f11045d;
        if (i == 0) {
            return new e(jVar);
        }
        if (i == 1) {
            return new j(jVar);
        }
        if (i == 2) {
            return new k(jVar);
        }
        return new e(jVar);
    }
}
