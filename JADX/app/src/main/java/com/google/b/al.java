package com.google.b;

import com.google.b.aa;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class al<K, V> extends LinkedHashMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final al f8952b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f8953a;

    private al() {
        this.f8953a = true;
    }

    private al(Map<K, V> map) {
        super(map);
        this.f8953a = true;
    }

    static {
        al alVar = new al();
        f8952b = alVar;
        alVar.c();
    }

    public static <K, V> al<K, V> a() {
        return f8952b;
    }

    public void a(al<K, V> alVar) {
        e();
        if (alVar.isEmpty()) {
            return;
        }
        putAll(alVar);
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return isEmpty() ? Collections.emptySet() : super.entrySet();
    }

    @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void clear() {
        e();
        super.clear();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        e();
        aa.a(k);
        aa.a(v);
        return (V) super.put(k, v);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        e();
        b(map);
        super.putAll(map);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        e();
        return (V) super.remove(obj);
    }

    private static void b(Map<?, ?> map) {
        for (Object obj : map.keySet()) {
            aa.a(obj);
            aa.a(map.get(obj));
        }
    }

    private static boolean a(Object obj, Object obj2) {
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        return obj.equals(obj2);
    }

    static <K, V> boolean a(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !a(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        return (obj instanceof Map) && a((Map) this, (Map) obj);
    }

    private static int a(Object obj) {
        if (obj instanceof byte[]) {
            return aa.c((byte[]) obj);
        }
        if (obj instanceof aa.c) {
            throw new UnsupportedOperationException();
        }
        return obj.hashCode();
    }

    static <K, V> int a(Map<K, V> map) {
        int iA = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iA += a(entry.getValue()) ^ a(entry.getKey());
        }
        return iA;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        return a((Map) this);
    }

    public al<K, V> b() {
        return isEmpty() ? new al<>() : new al<>(this);
    }

    public void c() {
        this.f8953a = false;
    }

    public boolean d() {
        return this.f8953a;
    }

    private void e() {
        if (!d()) {
            throw new UnsupportedOperationException();
        }
    }
}
