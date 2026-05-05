package com.google.gson.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class g<K, V> extends AbstractMap<K, V> implements Serializable {
    static final /* synthetic */ boolean f = true;
    private static final Comparator<Comparable> g = new Comparator<Comparable>() { // from class: com.google.gson.internal.g.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Comparator<? super K> f10771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    d<K, V> f10772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f10773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f10774d;
    final d<K, V> e;
    private g<K, V>.a h;
    private g<K, V>.b i;

    public g() {
        this(g);
    }

    public g(Comparator<? super K> comparator) {
        this.f10773c = 0;
        this.f10774d = 0;
        this.e = new d<>();
        this.f10771a = comparator == null ? g : comparator;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f10773c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        d<K, V> dVarA = a(obj);
        if (dVarA != null) {
            return dVarA.g;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return a(obj) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V put(K k, V v) {
        Objects.requireNonNull(k, "key == null");
        d<K, V> dVarA = a((Object) k, true);
        V v2 = dVarA.g;
        dVarA.g = v;
        return v2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this.f10772b = null;
        this.f10773c = 0;
        this.f10774d++;
        d<K, V> dVar = this.e;
        dVar.e = dVar;
        dVar.f10785d = dVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        d<K, V> dVarB = b(obj);
        if (dVarB != null) {
            return dVarB.g;
        }
        return null;
    }

    d<K, V> a(K k, boolean z) {
        int iCompare;
        d<K, V> dVar;
        Comparator<? super K> comparator = this.f10771a;
        d<K, V> dVar2 = this.f10772b;
        if (dVar2 != null) {
            Comparable comparable = comparator == g ? (Comparable) k : null;
            while (true) {
                if (comparable != null) {
                    iCompare = comparable.compareTo(dVar2.f);
                } else {
                    iCompare = comparator.compare(k, dVar2.f);
                }
                if (iCompare == 0) {
                    return dVar2;
                }
                d<K, V> dVar3 = iCompare < 0 ? dVar2.f10783b : dVar2.f10784c;
                if (dVar3 == null) {
                    break;
                }
                dVar2 = dVar3;
            }
        } else {
            iCompare = 0;
        }
        if (!z) {
            return null;
        }
        d<K, V> dVar4 = this.e;
        if (dVar2 == null) {
            if (comparator == g && !(k instanceof Comparable)) {
                throw new ClassCastException(k.getClass().getName() + " is not Comparable");
            }
            dVar = new d<>(dVar2, k, dVar4, dVar4.e);
            this.f10772b = dVar;
        } else {
            dVar = new d<>(dVar2, k, dVar4, dVar4.e);
            if (iCompare < 0) {
                dVar2.f10783b = dVar;
            } else {
                dVar2.f10784c = dVar;
            }
            b(dVar2, true);
        }
        this.f10773c++;
        this.f10774d++;
        return dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    d<K, V> a(Object obj) {
        if (obj == 0) {
            return null;
        }
        try {
            return a(obj, false);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    d<K, V> a(Map.Entry<?, ?> entry) {
        d<K, V> dVarA = a(entry.getKey());
        if (dVarA != null && a(dVarA.g, entry.getValue())) {
            return dVarA;
        }
        return null;
    }

    private boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    void a(d<K, V> dVar, boolean z) {
        int i;
        if (z) {
            dVar.e.f10785d = dVar.f10785d;
            dVar.f10785d.e = dVar.e;
        }
        d<K, V> dVar2 = dVar.f10783b;
        d<K, V> dVar3 = dVar.f10784c;
        d<K, V> dVar4 = dVar.f10782a;
        int i2 = 0;
        if (dVar2 != null && dVar3 != null) {
            d<K, V> dVarB = dVar2.h > dVar3.h ? dVar2.b() : dVar3.a();
            a((d) dVarB, false);
            d<K, V> dVar5 = dVar.f10783b;
            if (dVar5 != null) {
                i = dVar5.h;
                dVarB.f10783b = dVar5;
                dVar5.f10782a = dVarB;
                dVar.f10783b = null;
            } else {
                i = 0;
            }
            d<K, V> dVar6 = dVar.f10784c;
            if (dVar6 != null) {
                i2 = dVar6.h;
                dVarB.f10784c = dVar6;
                dVar6.f10782a = dVarB;
                dVar.f10784c = null;
            }
            dVarB.h = Math.max(i, i2) + 1;
            a((d) dVar, (d) dVarB);
            return;
        }
        if (dVar2 != null) {
            a((d) dVar, (d) dVar2);
            dVar.f10783b = null;
        } else if (dVar3 != null) {
            a((d) dVar, (d) dVar3);
            dVar.f10784c = null;
        } else {
            a((d) dVar, (d) null);
        }
        b(dVar4, false);
        this.f10773c--;
        this.f10774d++;
    }

    d<K, V> b(Object obj) {
        d<K, V> dVarA = a(obj);
        if (dVarA != null) {
            a((d) dVarA, true);
        }
        return dVarA;
    }

    private void a(d<K, V> dVar, d<K, V> dVar2) {
        d<K, V> dVar3 = dVar.f10782a;
        dVar.f10782a = null;
        if (dVar2 != null) {
            dVar2.f10782a = dVar3;
        }
        if (dVar3 != null) {
            if (dVar3.f10783b == dVar) {
                dVar3.f10783b = dVar2;
                return;
            } else {
                if (!f && dVar3.f10784c != dVar) {
                    throw new AssertionError();
                }
                dVar3.f10784c = dVar2;
                return;
            }
        }
        this.f10772b = dVar2;
    }

    private void b(d<K, V> dVar, boolean z) {
        while (dVar != null) {
            d<K, V> dVar2 = dVar.f10783b;
            d<K, V> dVar3 = dVar.f10784c;
            int i = dVar2 != null ? dVar2.h : 0;
            int i2 = dVar3 != null ? dVar3.h : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                d<K, V> dVar4 = dVar3.f10783b;
                d<K, V> dVar5 = dVar3.f10784c;
                int i4 = (dVar4 != null ? dVar4.h : 0) - (dVar5 != null ? dVar5.h : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    a((d) dVar);
                } else {
                    if (!f && i4 != 1) {
                        throw new AssertionError();
                    }
                    b((d) dVar3);
                    a((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                d<K, V> dVar6 = dVar2.f10783b;
                d<K, V> dVar7 = dVar2.f10784c;
                int i5 = (dVar6 != null ? dVar6.h : 0) - (dVar7 != null ? dVar7.h : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    b((d) dVar);
                } else {
                    if (!f && i5 != -1) {
                        throw new AssertionError();
                    }
                    a((d) dVar2);
                    b((d) dVar);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                dVar.h = i + 1;
                if (z) {
                    return;
                }
            } else {
                if (!f && i3 != -1 && i3 != 1) {
                    throw new AssertionError();
                }
                dVar.h = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            dVar = dVar.f10782a;
        }
    }

    private void a(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f10783b;
        d<K, V> dVar3 = dVar.f10784c;
        d<K, V> dVar4 = dVar3.f10783b;
        d<K, V> dVar5 = dVar3.f10784c;
        dVar.f10784c = dVar4;
        if (dVar4 != null) {
            dVar4.f10782a = dVar;
        }
        a((d) dVar, (d) dVar3);
        dVar3.f10783b = dVar;
        dVar.f10782a = dVar3;
        dVar.h = Math.max(dVar2 != null ? dVar2.h : 0, dVar4 != null ? dVar4.h : 0) + 1;
        dVar3.h = Math.max(dVar.h, dVar5 != null ? dVar5.h : 0) + 1;
    }

    private void b(d<K, V> dVar) {
        d<K, V> dVar2 = dVar.f10783b;
        d<K, V> dVar3 = dVar.f10784c;
        d<K, V> dVar4 = dVar2.f10783b;
        d<K, V> dVar5 = dVar2.f10784c;
        dVar.f10783b = dVar5;
        if (dVar5 != null) {
            dVar5.f10782a = dVar;
        }
        a((d) dVar, (d) dVar2);
        dVar2.f10784c = dVar;
        dVar.f10782a = dVar2;
        dVar.h = Math.max(dVar3 != null ? dVar3.h : 0, dVar5 != null ? dVar5.h : 0) + 1;
        dVar2.h = Math.max(dVar.h, dVar4 != null ? dVar4.h : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        g<K, V>.a aVar = this.h;
        if (aVar != null) {
            return aVar;
        }
        g<K, V>.a aVar2 = new a();
        this.h = aVar2;
        return aVar2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<K> keySet() {
        g<K, V>.b bVar = this.i;
        if (bVar != null) {
            return bVar;
        }
        g<K, V>.b bVar2 = new b();
        this.i = bVar2;
        return bVar2;
    }

    static final class d<K, V> implements Map.Entry<K, V> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        d<K, V> f10782a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<K, V> f10783b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d<K, V> f10784c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d<K, V> f10785d;
        d<K, V> e;
        final K f;
        V g;
        int h;

        d() {
            this.f = null;
            this.e = this;
            this.f10785d = this;
        }

        d(d<K, V> dVar, K k, d<K, V> dVar2, d<K, V> dVar3) {
            this.f10782a = dVar;
            this.f = k;
            this.h = 1;
            this.f10785d = dVar2;
            this.e = dVar3;
            dVar3.f10785d = this;
            dVar2.e = this;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            V v2 = this.g;
            this.g = v;
            return v2;
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            K k = this.f;
            if (k == null) {
                if (entry.getKey() != null) {
                    return false;
                }
            } else if (!k.equals(entry.getKey())) {
                return false;
            }
            V v = this.g;
            if (v == null) {
                if (entry.getValue() != null) {
                    return false;
                }
            } else if (!v.equals(entry.getValue())) {
                return false;
            }
            return true;
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            K k = this.f;
            int iHashCode = k == null ? 0 : k.hashCode();
            V v = this.g;
            return iHashCode ^ (v != null ? v.hashCode() : 0);
        }

        public String toString() {
            return this.f + "=" + this.g;
        }

        public d<K, V> a() {
            d<K, V> dVar = this;
            for (d<K, V> dVar2 = this.f10783b; dVar2 != null; dVar2 = dVar2.f10783b) {
                dVar = dVar2;
            }
            return dVar;
        }

        public d<K, V> b() {
            d<K, V> dVar = this;
            for (d<K, V> dVar2 = this.f10784c; dVar2 != null; dVar2 = dVar2.f10784c) {
                dVar = dVar2;
            }
            return dVar;
        }
    }

    private abstract class c<T> implements Iterator<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        d<K, V> f10779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        d<K, V> f10780c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f10781d;

        c() {
            this.f10779b = g.this.e.f10785d;
            this.f10781d = g.this.f10774d;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f10779b != g.this.e;
        }

        final d<K, V> b() {
            d<K, V> dVar = this.f10779b;
            if (dVar == g.this.e) {
                throw new NoSuchElementException();
            }
            if (g.this.f10774d != this.f10781d) {
                throw new ConcurrentModificationException();
            }
            this.f10779b = dVar.f10785d;
            this.f10780c = dVar;
            return dVar;
        }

        @Override // java.util.Iterator
        public final void remove() {
            d<K, V> dVar = this.f10780c;
            if (dVar == null) {
                throw new IllegalStateException();
            }
            g.this.a((d) dVar, true);
            this.f10780c = null;
            this.f10781d = g.this.f10774d;
        }
    }

    class a extends AbstractSet<Map.Entry<K, V>> {
        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f10773c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<Map.Entry<K, V>> iterator() {
            return new g<K, V>.c<Map.Entry<K, V>>() { // from class: com.google.gson.internal.g.a.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map.Entry<K, V> next() {
                    return b();
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return (obj instanceof Map.Entry) && g.this.a((Map.Entry<?, ?>) obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            d<K, V> dVarA;
            if (!(obj instanceof Map.Entry) || (dVarA = g.this.a((Map.Entry<?, ?>) obj)) == null) {
                return false;
            }
            g.this.a((d) dVarA, true);
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }
    }

    final class b extends AbstractSet<K> {
        b() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return g.this.f10773c;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator<K> iterator() {
            return new g<K, V>.c<K>() { // from class: com.google.gson.internal.g.b.1
                {
                    g gVar = g.this;
                }

                @Override // java.util.Iterator
                public K next() {
                    return b().f;
                }
            };
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean contains(Object obj) {
            return g.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean remove(Object obj) {
            return g.this.b(obj) != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public void clear() {
            g.this.clear();
        }
    }
}
