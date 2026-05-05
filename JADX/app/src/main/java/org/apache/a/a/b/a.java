package org.apache.a.a.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private K f18205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private V f18206b;

    protected a(K k, V v) {
        this.f18205a = k;
        this.f18206b = v;
    }

    public K getKey() {
        return this.f18205a;
    }

    public V getValue() {
        return this.f18206b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public V setValue(V v) {
        V v2 = this.f18206b;
        this.f18206b = v;
        return v2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
