package com.google.b;

import com.google.b.u;
import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class bl<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<bl<K, V>.d> f8987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f8988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8989d;
    private volatile bl<K, V>.f e;
    private Map<K, V> f;
    private volatile bl<K, V>.b g;

    static <FieldDescriptorType extends u.a<FieldDescriptorType>> bl<FieldDescriptorType, Object> a(int i) {
        return (bl<FieldDescriptorType, Object>) new bl<FieldDescriptorType, Object>(i) { // from class: com.google.b.bl.1
            @Override // com.google.b.bl, java.util.AbstractMap, java.util.Map
            public /* synthetic */ Object put(Object obj, Object obj2) {
                return super.put((u.a) obj, obj2);
            }

            @Override // com.google.b.bl
            public void a() {
                if (!b()) {
                    for (int i2 = 0; i2 < c(); i2++) {
                        Map.Entry<FieldDescriptorType, Object> entryB = b(i2);
                        if (((u.a) entryB.getKey()).d()) {
                            entryB.setValue(Collections.unmodifiableList((List) entryB.getValue()));
                        }
                    }
                    for (Map.Entry<FieldDescriptorType, Object> entry : e()) {
                        if (((u.a) entry.getKey()).d()) {
                            entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                        }
                    }
                }
                super.a();
            }
        };
    }

    private bl(int i) {
        this.f8986a = i;
        this.f8987b = Collections.emptyList();
        this.f8988c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }

    public void a() {
        Map<K, V> mapUnmodifiableMap;
        Map<K, V> mapUnmodifiableMap2;
        if (this.f8989d) {
            return;
        }
        if (this.f8988c.isEmpty()) {
            mapUnmodifiableMap = Collections.emptyMap();
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(this.f8988c);
        }
        this.f8988c = mapUnmodifiableMap;
        if (this.f.isEmpty()) {
            mapUnmodifiableMap2 = Collections.emptyMap();
        } else {
            mapUnmodifiableMap2 = Collections.unmodifiableMap(this.f);
        }
        this.f = mapUnmodifiableMap2;
        this.f8989d = true;
    }

    public boolean b() {
        return this.f8989d;
    }

    public int c() {
        return this.f8987b.size();
    }

    public Map.Entry<K, V> b(int i) {
        return this.f8987b.get(i);
    }

    public int d() {
        return this.f8988c.size();
    }

    public Iterable<Map.Entry<K, V>> e() {
        if (this.f8988c.isEmpty()) {
            return c.a();
        }
        return this.f8988c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f8987b.size() + this.f8988c.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f8988c.containsKey(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return this.f8987b.get(iA).getValue();
        }
        return this.f8988c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public V put(K k, V v) {
        g();
        int iA = a(k);
        if (iA >= 0) {
            return this.f8987b.get(iA).setValue(v);
        }
        i();
        int i = -(iA + 1);
        if (i >= this.f8986a) {
            return h().put(k, v);
        }
        int size = this.f8987b.size();
        int i2 = this.f8986a;
        if (size == i2) {
            bl<K, V>.d dVarRemove = this.f8987b.remove(i2 - 1);
            h().put(dVarRemove.getKey(), dVarRemove.getValue());
        }
        this.f8987b.add(i, new d(k, v));
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        g();
        if (!this.f8987b.isEmpty()) {
            this.f8987b.clear();
        }
        if (this.f8988c.isEmpty()) {
            return;
        }
        this.f8988c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        g();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return c(iA);
        }
        if (this.f8988c.isEmpty()) {
            return null;
        }
        return this.f8988c.remove(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public V c(int i) {
        g();
        V value = this.f8987b.remove(i).getValue();
        if (!this.f8988c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = h().entrySet().iterator();
            this.f8987b.add(new d(this, it.next()));
            it.remove();
        }
        return value;
    }

    private int a(K k) {
        int size = this.f8987b.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f8987b.get(size).getKey());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        int i = 0;
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f8987b.get(i2).getKey());
            if (iCompareTo2 < 0) {
                size = i2 - 1;
            } else {
                if (iCompareTo2 <= 0) {
                    return i2;
                }
                i = i2 + 1;
            }
        }
        return -(i + 1);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new f();
        }
        return this.e;
    }

    Set<Map.Entry<K, V>> f() {
        if (this.g == null) {
            this.g = new b();
        }
        return this.g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        if (this.f8989d) {
            throw new UnsupportedOperationException();
        }
    }

    private SortedMap<K, V> h() {
        g();
        if (this.f8988c.isEmpty() && !(this.f8988c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f8988c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.f8988c;
    }

    private void i() {
        g();
        if (!this.f8987b.isEmpty() || (this.f8987b instanceof ArrayList)) {
            return;
        }
        this.f8987b = new ArrayList(this.f8986a);
    }

    private class d implements Comparable<bl<K, V>.d>, Map.Entry<K, V> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final K f8997b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private V f8998c;

        d(bl blVar, Map.Entry<K, V> entry) {
            this(entry.getKey(), entry.getValue());
        }

        d(K k, V v) {
            this.f8997b = k;
            this.f8998c = v;
        }

        @Override // java.util.Map.Entry
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public K getKey() {
            return this.f8997b;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f8998c;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(bl<K, V>.d dVar) {
            return getKey().compareTo(dVar.getKey());
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            bl.this.g();
            V v2 = this.f8998c;
            this.f8998c = v;
            return v2;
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
            return a(this.f8997b, entry.getKey()) && a(this.f8998c, entry.getValue());
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f8997b;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.f8998c;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public String toString() {
            return this.f8997b + "=" + this.f8998c;
        }

        private boolean a(Object obj, Object obj2) {
            if (obj == null) {
                return obj2 == null;
            }
            return obj.equals(obj2);
        }
    }

    private class f extends AbstractSet<Map.Entry<K, V>> {
        private f() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new e();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return bl.this.size();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = bl.this.get(entry.getKey());
            Object value = entry.getValue();
            return obj2 == value || (obj2 != null && obj2.equals(value));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean add(Map.Entry<K, V> entry) {
            if (contains(entry)) {
                return false;
            }
            bl.this.put(entry.getKey(), entry.getValue());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            Map.Entry entry = (Map.Entry) obj;
            if (!contains(entry)) {
                return false;
            }
            bl.this.remove(entry.getKey());
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            bl.this.clear();
        }
    }

    private class b extends bl<K, V>.f {
        private b() {
            super();
        }

        @Override // com.google.b.bl.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new a();
        }
    }

    private class e implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f9000b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f9001c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f9002d;

        private e() {
            this.f9000b = -1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f9000b + 1 >= bl.this.f8987b.size()) {
                return !bl.this.f8988c.isEmpty() && b().hasNext();
            }
            return true;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            this.f9001c = true;
            int i = this.f9000b + 1;
            this.f9000b = i;
            if (i < bl.this.f8987b.size()) {
                return (Map.Entry) bl.this.f8987b.get(this.f9000b);
            }
            return b().next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.f9001c) {
                throw new IllegalStateException("remove() was called before next()");
            }
            this.f9001c = false;
            bl.this.g();
            if (this.f9000b < bl.this.f8987b.size()) {
                bl blVar = bl.this;
                int i = this.f9000b;
                this.f9000b = i - 1;
                blVar.c(i);
                return;
            }
            b().remove();
        }

        private Iterator<Map.Entry<K, V>> b() {
            if (this.f9002d == null) {
                this.f9002d = bl.this.f8988c.entrySet().iterator();
            }
            return this.f9002d;
        }
    }

    private class a implements Iterator<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Iterator<Map.Entry<K, V>> f8992c;

        private a() {
            this.f8991b = bl.this.f8987b.size();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            int i = this.f8991b;
            return (i > 0 && i <= bl.this.f8987b.size()) || b().hasNext();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            if (!b().hasNext()) {
                List list = bl.this.f8987b;
                int i = this.f8991b - 1;
                this.f8991b = i;
                return (Map.Entry) list.get(i);
            }
            return b().next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private Iterator<Map.Entry<K, V>> b() {
            if (this.f8992c == null) {
                this.f8992c = bl.this.f.entrySet().iterator();
            }
            return this.f8992c;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Iterator<Object> f8994a = new Iterator<Object>() { // from class: com.google.b.bl.c.1
            @Override // java.util.Iterator
            public boolean hasNext() {
                return false;
            }

            @Override // java.util.Iterator
            public Object next() {
                throw new NoSuchElementException();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Iterable<Object> f8995b = new Iterable<Object>() { // from class: com.google.b.bl.c.2
            @Override // java.lang.Iterable
            public Iterator<Object> iterator() {
                return c.f8994a;
            }
        };

        static <T> Iterable<T> a() {
            return (Iterable<T>) f8995b;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bl)) {
            return super.equals(obj);
        }
        bl blVar = (bl) obj;
        int size = size();
        if (size != blVar.size()) {
            return false;
        }
        int iC = c();
        if (iC != blVar.c()) {
            return entrySet().equals(blVar.entrySet());
        }
        for (int i = 0; i < iC; i++) {
            if (!b(i).equals(blVar.b(i))) {
                return false;
            }
        }
        if (iC != size) {
            return this.f8988c.equals(blVar.f8988c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iC = c();
        int iHashCode = 0;
        for (int i = 0; i < iC; i++) {
            iHashCode += this.f8987b.get(i).hashCode();
        }
        return d() > 0 ? iHashCode + this.f8988c.hashCode() : iHashCode;
    }
}
