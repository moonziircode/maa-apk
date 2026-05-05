package com.google.mlkit.common.b;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<K, V> f10837a = new HashMap();

    protected abstract V a(K k);

    public V b(K k) {
        synchronized (this.f10837a) {
            if (this.f10837a.containsKey(k)) {
                return this.f10837a.get(k);
            }
            V vA = a(k);
            this.f10837a.put(k, vA);
            return vA;
        }
    }
}
