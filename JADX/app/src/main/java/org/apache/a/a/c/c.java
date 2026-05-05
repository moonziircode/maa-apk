package org.apache.a.a.c;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class c<K, V> extends org.apache.a.a.c.b<K, V> implements Serializable, org.apache.a.a.c<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<K> f18208b;

    public c() {
        this(new HashMap());
    }

    protected c(Map<K, V> map) {
        super(map);
        ArrayList arrayList = new ArrayList();
        this.f18208b = arrayList;
        arrayList.addAll(a().keySet());
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public V put(K k, V v) {
        if (a().containsKey(k)) {
            return a().put(k, v);
        }
        V vPut = a().put(k, v);
        this.f18208b.add(k);
        return vPut;
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public void putAll(Map<? extends K, ? extends V> map) {
        for (Map.Entry<? extends K, ? extends V> entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public V remove(Object obj) {
        if (!a().containsKey(obj)) {
            return null;
        }
        V vRemove = a().remove(obj);
        this.f18208b.remove(obj);
        return vRemove;
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public void clear() {
        a().clear();
        this.f18208b.clear();
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public Set<K> keySet() {
        return new b(this);
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public Collection<V> values() {
        return new e(this);
    }

    @Override // org.apache.a.a.c.b, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        return new a(this, this.f18208b);
    }

    @Override // org.apache.a.a.c.b
    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            if (key == this) {
                key = "(this Map)";
            }
            sb.append(key);
            sb.append('=');
            if (value == this) {
                value = "(this Map)";
            }
            sb.append(value);
        }
        sb.append('}');
        return sb.toString();
    }

    public K a(int i) {
        return this.f18208b.get(i);
    }

    public V b(int i) {
        return get(this.f18208b.get(i));
    }

    public V a(int i, V v) {
        return put(this.f18208b.get(i), v);
    }

    public V a(int i, K k, V v) {
        if (i < 0 || i > this.f18208b.size()) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + this.f18208b.size());
        }
        Map<K, V> mapA = a();
        if (mapA.containsKey(k)) {
            V vRemove = mapA.remove(k);
            int iIndexOf = this.f18208b.indexOf(k);
            this.f18208b.remove(iIndexOf);
            if (iIndexOf < i) {
                i--;
            }
            this.f18208b.add(i, k);
            mapA.put(k, v);
            return vRemove;
        }
        this.f18208b.add(i, k);
        mapA.put(k, v);
        return null;
    }

    public V c(int i) {
        return remove(a(i));
    }

    static class e<V> extends AbstractList<V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<Object, V> f18217a;

        e(c<?, V> cVar) {
            this.f18217a = cVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f18217a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean contains(Object obj) {
            return this.f18217a.containsValue(obj);
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public void clear() {
            this.f18217a.clear();
        }

        @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<V> iterator() {
            return new org.apache.a.a.a.a<Map.Entry<Object, V>, V>(this.f18217a.entrySet().iterator()) { // from class: org.apache.a.a.c.c.e.1
                @Override // java.util.Iterator
                public V next() {
                    return a().next().getValue();
                }
            };
        }

        @Override // java.util.AbstractList, java.util.List
        public V get(int i) {
            return this.f18217a.b(i);
        }

        @Override // java.util.AbstractList, java.util.List
        public V set(int i, V v) {
            return this.f18217a.a(i, v);
        }

        @Override // java.util.AbstractList, java.util.List
        public V remove(int i) {
            return this.f18217a.c(i);
        }
    }

    static class b<K> extends AbstractSet<K> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, Object> f18212a;

        b(c<K, ?> cVar) {
            this.f18212a = cVar;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18212a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return this.f18212a.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f18212a.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new org.apache.a.a.a.a<Map.Entry<K, Object>, K>(this.f18212a.entrySet().iterator()) { // from class: org.apache.a.a.c.c.b.1
                @Override // java.util.Iterator
                public K next() {
                    return a().next().getKey();
                }
            };
        }
    }

    static class a<K, V> extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, V> f18209a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<K> f18210b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set<Map.Entry<K, V>> f18211c;

        public a(c<K, V> cVar, List<K> list) {
            this.f18209a = cVar;
            this.f18210b = list;
        }

        private Set<Map.Entry<K, V>> a() {
            if (this.f18211c == null) {
                this.f18211c = this.f18209a.a().entrySet();
            }
            return this.f18211c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f18209a.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean isEmpty() {
            return this.f18209a.isEmpty();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return a().contains(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean containsAll(Collection<?> collection) {
            return a().containsAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            if (!(obj instanceof Map.Entry) || !a().contains(obj)) {
                return false;
            }
            this.f18209a.remove(((Map.Entry) obj).getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            this.f18209a.clear();
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            return a().equals(obj);
        }

        @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
        public int hashCode() {
            return a().hashCode();
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            return a().toString();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new C0280c(this.f18209a, this.f18210b);
        }
    }

    /* JADX INFO: renamed from: org.apache.a.a.c.c$c, reason: collision with other inner class name */
    static class C0280c<K, V> extends org.apache.a.a.a.a<K, Map.Entry<K, V>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, V> f18214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private K f18215b;

        C0280c(c<K, V> cVar, List<K> list) {
            super(list.iterator());
            this.f18215b = null;
            this.f18214a = cVar;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            K next = a().next();
            this.f18215b = next;
            return new d(this.f18214a, next);
        }

        @Override // org.apache.a.a.a.a, java.util.Iterator
        public void remove() {
            super.remove();
            this.f18214a.a().remove(this.f18215b);
        }
    }

    static class d<K, V> extends org.apache.a.a.b.b<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c<K, V> f18216a;

        d(c<K, V> cVar, K k) {
            super(k, null);
            this.f18216a = cVar;
        }

        @Override // org.apache.a.a.b.a, java.util.Map.Entry
        public V getValue() {
            return this.f18216a.get(getKey());
        }

        @Override // org.apache.a.a.b.b, org.apache.a.a.b.a, java.util.Map.Entry
        public V setValue(V v) {
            return this.f18216a.a().put(getKey(), v);
        }
    }
}
