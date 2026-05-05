package com.google.android.gms.f.j;

import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class jz<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jz f6090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6091b;

    static {
        jz jzVar = new jz();
        f6090a = jzVar;
        jzVar.f6091b = false;
    }

    private jz() {
        this.f6091b = true;
    }

    private static int a(Object obj) {
        if (obj instanceof byte[]) {
            return jf.a((byte[]) obj);
        }
        if (obj instanceof iz) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    public static <K, V> jz<K, V> a() {
        return f6090a;
    }

    private final void e() {
        if (!this.f6091b) {
            throw new UnsupportedOperationException();
        }
    }

    public final void a(jz<K, V> jzVar) {
        e();
        if (jzVar.isEmpty()) {
            return;
        }
        putAll(jzVar);
    }

    public final jz<K, V> b() {
        return isEmpty() ? new jz<>() : new jz<>(this);
    }

    public final void c() {
        this.f6091b = false;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void clear() {
        e();
        super.clear();
    }

    public final boolean d() {
        return this.f6091b;
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        if (this == map) {
            return true;
        }
        if (size() != map.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!map.containsKey(entry.getKey())) {
                return false;
            }
            V value = entry.getValue();
            Object obj2 = map.get(entry.getKey());
            if (!(((value instanceof byte[]) && (obj2 instanceof byte[])) ? Arrays.equals((byte[]) value, (byte[]) obj2) : value.equals(obj2))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iA = 0;
        for (Map.Entry<K, V> entry : entrySet()) {
            iA += a(entry.getValue()) ^ a(entry.getKey());
        }
        return iA;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V put(K k, V v) {
        e();
        jf.a(k);
        jf.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final void putAll(Map<? extends K, ? extends V> map) {
        e();
        for (K k : map.keySet()) {
            jf.a(k);
            jf.a(map.get(k));
        }
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        e();
        return (V) super.remove(obj);
    }

    private jz(Map<K, V> map) {
        super(map);
        this.f6091b = true;
    }
}
