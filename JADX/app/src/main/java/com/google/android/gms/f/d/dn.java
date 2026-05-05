package com.google.android.gms.f.d;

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
class dn<K extends Comparable<K>, V> extends AbstractMap<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<du> f5522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<K, V> f5523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5524d;
    private volatile dw e;
    private Map<K, V> f;
    private volatile dq g;

    private dn(int i) {
        this.f5521a = i;
        this.f5522b = Collections.emptyList();
        this.f5523c = Collections.emptyMap();
        this.f = Collections.emptyMap();
    }

    /* synthetic */ dn(int i, Cdo cdo) {
        this(i);
    }

    private final int a(K k) {
        int size = this.f5522b.size() - 1;
        if (size >= 0) {
            int iCompareTo = k.compareTo((Comparable) this.f5522b.get(size).getKey());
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
            int iCompareTo2 = k.compareTo((Comparable) this.f5522b.get(i2).getKey());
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

    static <FieldDescriptorType extends bd<FieldDescriptorType>> dn<FieldDescriptorType, Object> a(int i) {
        return new Cdo(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final V c(int i) {
        f();
        V v = (V) this.f5522b.remove(i).getValue();
        if (!this.f5523c.isEmpty()) {
            Iterator<Map.Entry<K, V>> it = g().entrySet().iterator();
            this.f5522b.add(new du(this, it.next()));
            it.remove();
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        if (this.f5524d) {
            throw new UnsupportedOperationException();
        }
    }

    private final SortedMap<K, V> g() {
        f();
        if (this.f5523c.isEmpty() && !(this.f5523c instanceof TreeMap)) {
            TreeMap treeMap = new TreeMap();
            this.f5523c = treeMap;
            this.f = treeMap.descendingMap();
        }
        return (SortedMap) this.f5523c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final V put(K k, V v) {
        f();
        int iA = a(k);
        if (iA >= 0) {
            return (V) this.f5522b.get(iA).setValue(v);
        }
        f();
        if (this.f5522b.isEmpty() && !(this.f5522b instanceof ArrayList)) {
            this.f5522b = new ArrayList(this.f5521a);
        }
        int i = -(iA + 1);
        if (i >= this.f5521a) {
            return g().put(k, v);
        }
        int size = this.f5522b.size();
        int i2 = this.f5521a;
        if (size == i2) {
            du duVarRemove = this.f5522b.remove(i2 - 1);
            g().put((Comparable) duVarRemove.getKey(), duVarRemove.getValue());
        }
        this.f5522b.add(i, new du(this, k, v));
        return null;
    }

    public void a() {
        if (this.f5524d) {
            return;
        }
        this.f5523c = this.f5523c.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f5523c);
        this.f = this.f.isEmpty() ? Collections.emptyMap() : Collections.unmodifiableMap(this.f);
        this.f5524d = true;
    }

    public final Map.Entry<K, V> b(int i) {
        return this.f5522b.get(i);
    }

    public final boolean b() {
        return this.f5524d;
    }

    public final int c() {
        return this.f5522b.size();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        f();
        if (!this.f5522b.isEmpty()) {
            this.f5522b.clear();
        }
        if (this.f5523c.isEmpty()) {
            return;
        }
        this.f5523c.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        Comparable comparable = (Comparable) obj;
        return a(comparable) >= 0 || this.f5523c.containsKey(comparable);
    }

    public final Iterable<Map.Entry<K, V>> d() {
        return this.f5523c.isEmpty() ? dr.a() : this.f5523c.entrySet();
    }

    final Set<Map.Entry<K, V>> e() {
        if (this.g == null) {
            this.g = new dq(this, null);
        }
        return this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map.Entry<K, V>> entrySet() {
        if (this.e == null) {
            this.e = new dw(this, null);
        }
        return this.e;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dn)) {
            return super.equals(obj);
        }
        dn dnVar = (dn) obj;
        int size = size();
        if (size != dnVar.size()) {
            return false;
        }
        int iC = c();
        if (iC != dnVar.c()) {
            return entrySet().equals(dnVar.entrySet());
        }
        for (int i = 0; i < iC; i++) {
            if (!b(i).equals(dnVar.b(i))) {
                return false;
            }
        }
        if (iC != size) {
            return this.f5523c.equals(dnVar.f5523c);
        }
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V get(Object obj) {
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        return iA >= 0 ? (V) this.f5522b.get(iA).getValue() : this.f5523c.get(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int hashCode() {
        int iC = c();
        int iHashCode = 0;
        for (int i = 0; i < iC; i++) {
            iHashCode += this.f5522b.get(i).hashCode();
        }
        return this.f5523c.size() > 0 ? iHashCode + this.f5523c.hashCode() : iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public V remove(Object obj) {
        f();
        Comparable comparable = (Comparable) obj;
        int iA = a(comparable);
        if (iA >= 0) {
            return c(iA);
        }
        if (this.f5523c.isEmpty()) {
            return null;
        }
        return this.f5523c.remove(comparable);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this.f5522b.size() + this.f5523c.size();
    }
}
