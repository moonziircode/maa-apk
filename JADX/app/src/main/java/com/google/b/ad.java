package com.google.b;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ad extends ae {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ar f8926b;

    public ar a() {
        return a(this.f8926b);
    }

    @Override // com.google.b.ae
    public int hashCode() {
        return a().hashCode();
    }

    @Override // com.google.b.ae
    public boolean equals(Object obj) {
        return a().equals(obj);
    }

    public String toString() {
        return a().toString();
    }

    static class a<K> implements Map.Entry<K, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Map.Entry<K, ad> f8927a;

        private a(Map.Entry<K, ad> entry) {
            this.f8927a = entry;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f8927a.getKey();
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            ad value = this.f8927a.getValue();
            if (value == null) {
                return null;
            }
            return value.a();
        }

        public ad a() {
            return this.f8927a.getValue();
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            if (!(obj instanceof ar)) {
                throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
            }
            return this.f8927a.getValue().b((ar) obj);
        }
    }

    static class b<K> implements Iterator<Map.Entry<K, Object>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<Map.Entry<K, Object>> f8928a;

        public b(Iterator<Map.Entry<K, Object>> it) {
            this.f8928a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f8928a.hasNext();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, Object> next() {
            Map.Entry<K, Object> next = this.f8928a.next();
            return next.getValue() instanceof ad ? new a(next) : next;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f8928a.remove();
        }
    }
}
