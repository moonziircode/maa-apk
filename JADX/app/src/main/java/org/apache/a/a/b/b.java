package org.apache.a.a.b;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<K, V> extends a<K, V> implements Map.Entry<K, V> {
    protected b(K k, V v) {
        super(k, v);
    }

    @Override // org.apache.a.a.b.a, java.util.Map.Entry
    public V setValue(V v) {
        return (V) super.setValue(v);
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (getKey() != null ? getKey().equals(entry.getKey()) : entry.getKey() == null) {
            if (getValue() == null) {
                if (entry.getValue() == null) {
                    return true;
                }
            } else if (getValue().equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (getKey() == null ? 0 : getKey().hashCode()) ^ (getValue() != null ? getValue().hashCode() : 0);
    }
}
