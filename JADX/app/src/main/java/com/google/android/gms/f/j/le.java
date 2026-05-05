package com.google.android.gms.f.j;

import java.lang.Comparable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
class le<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6130a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f6133d;
    private volatile lc e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<kx> f6131b = Collections.emptyList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f6132c = Collections.emptyMap();
    private Map<K, V> f = Collections.emptyMap();

    private final int a(K k) {
        int size = this.f6131b.size() - 1;
        int i = 0;
        if (size >= 0) {
            int iCompareTo = k.compareTo(this.f6131b.get(size).a());
            if (iCompareTo > 0) {
                return -(size + 2);
            }
            if (iCompareTo == 0) {
                return size;
            }
        }
        while (i <= size) {
            int i2 = (i + size) / 2;
            int iCompareTo2 = k.compareTo(this.f6131b.get(i2).a());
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

    /* JADX INFO: Access modifiers changed from: private */
    public final V b(int i) {
        f();
        V v = (V) this.f6131b.remove(i).getValue();
        if (!this.f6132c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = e().entrySet().iterator();
            List<kx> list = this.f6131b;
            Map.Entry<K, V> next = it.next();
            list.add(new kx(this, next.getKey(), next.getValue()));
            it.remove();
        }
        return v;
    }

    private final SortedMap<K, V> e() {
        f();
        if (this.f6132c.isEmpty() && !(this.f6132c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f6132c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.f6132c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.f6133d) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        f();
        int iA = a(k);
        if (iA >= 0) {
            return (V) this.f6131b.get(iA).setValue(v);
        }
        f();
        if (this.f6131b.isEmpty() && !(this.f6131b instanceof ArrayList)) {
            this.f6131b = new ArrayList(this.f6130a);
        }
        int i = -(iA + 1);
        if (i >= this.f6130a) {
            return e().put(k, v);
        }
        int size = this.f6131b.size();
        int i2 = this.f6130a;
        if (size == i2) {
            kx kxVarRemove = this.f6131b.remove(i2 - 1);
            e().put(kxVarRemove.a(), kxVarRemove.getValue());
        }
        this.f6131b.add(i, new kx(this, k, v));
        return null;
    }

    public final Map.Entry<K, V> a(int i) {
        return this.f6131b.get(i);
    }

    public void a() {
        if (this.f6133d) {
            return;
        }
        this.f6132c = this.f6132c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f6132c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.f6133d = true;
    }

    public final int b() {
        return this.f6131b.size();
    }

    public final Iterable<Map.Entry<K, V>> c() {
        return this.f6132c.isEmpty() ? kw.a() : this.f6132c.entrySet();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (!this.f6131b.isEmpty()) {
            this.f6131b.clear();
        }
        if (this.f6132c.isEmpty()) {
            return;
        }
        this.f6132c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f6132c.containsKey(comparable);
    }

    public final boolean d() {
        return this.f6133d;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new lc(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof le)) {
            return super.equals(obj);
        }
        le leVar = (le) obj;
        int size = size();
        if (size != leVar.size()) {
            return false;
        }
        int iB = b();
        if (iB != leVar.b()) {
            return entrySet().equals(leVar.entrySet());
        }
        for (int i = 0; i < iB; i++) {
            if (!a(i).equals(leVar.a(i))) {
                return false;
            }
        }
        if (iB != size) {
            return this.f6132c.equals(leVar.f6132c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? (V) this.f6131b.get(iA).getValue() : this.f6132c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        int iB = b();
        int iHashCode = 0;
        for (int i = 0; i < iB; i++) {
            iHashCode += this.f6131b.get(i).hashCode();
        }
        return this.f6132c.size() > 0 ? iHashCode + this.f6132c.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return b(iA);
        }
        if (this.f6132c.isEmpty()) {
            return null;
        }
        return this.f6132c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f6131b.size() + this.f6132c.size();
    }
}
