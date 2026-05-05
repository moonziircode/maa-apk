package com.google.android.gms.f.d;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class bw<K> implements Map.Entry<K, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map.Entry<K, bu> f5461a;

    private bw(Map.Entry<K, bu> entry) {
        this.f5461a = entry;
    }

    public final bu a() {
        return this.f5461a.getValue();
    }

    @Override // java.util.Map.Entry
    public final K getKey() {
        return this.f5461a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f5461a.getValue() == null) {
            return null;
        }
        return bu.a();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof cs) {
            return this.f5461a.getValue().a((cs) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }
}
