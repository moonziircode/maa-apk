package com.google.android.gms.f.l;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class at<K, V> extends AbstractMap<K, V> implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f6385d = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    transient int[] f6386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NullableDecl
    transient Object[] f6387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NullableDecl
    transient Object[] f6388c;

    @NullableDecl
    private transient Object e;
    private transient int f;
    private transient int g;

    @NullableDecl
    private transient Set<K> h;

    @NullableDecl
    private transient Set<Map.Entry<K, V>> i;

    @NullableDecl
    private transient Collection<V> j;

    at() {
        a(3);
    }

    private final int a(int i, int i2, int i3, int i4) {
        Object objA = au.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            au.a(objA, i3 & i5, i4 + 1);
        }
        Object obj = this.e;
        int[] iArr = this.f6386a;
        for (int i6 = 0; i6 <= i; i6++) {
            int iA = au.a(obj, i6);
            while (iA != 0) {
                int i7 = iA - 1;
                int i8 = iArr[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iA2 = au.a(objA, i10);
                au.a(objA, i10, iA);
                iArr[i7] = ((~i5) & i9) | (iA2 & i5);
                iA = i8 & i;
            }
        }
        this.e = objA;
        c(i5);
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int a(@NullableDecl Object obj) {
        if (a()) {
            return -1;
        }
        int iA = av.a(obj);
        int iF = f();
        int iA2 = au.a(this.e, iA & iF);
        if (iA2 != 0) {
            int i = ~iF;
            int i2 = iA & i;
            do {
                int i3 = iA2 - 1;
                int i4 = this.f6386a[i3];
                if ((i4 & i) == i2 && n.a(obj, this.f6387b[i3])) {
                    return i3;
                }
                iA2 = i4 & iF;
            } while (iA2 != 0);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NullableDecl
    public final Object b(@NullableDecl Object obj) {
        if (a()) {
            return f6385d;
        }
        int iF = f();
        int iA = au.a(obj, null, iF, this.e, this.f6386a, this.f6387b, null);
        if (iA == -1) {
            return f6385d;
        }
        Object obj2 = this.f6388c[iA];
        a(iA, iF);
        this.g--;
        c();
        return obj2;
    }

    private final void c(int i) {
        this.f = ((32 - Integer.numberOfLeadingZeros(i)) & 31) | (this.f & (-32));
    }

    static /* synthetic */ int d(at atVar) {
        int i = atVar.g;
        atVar.g = i - 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int f() {
        return (1 << (this.f & 31)) - 1;
    }

    final void a(int i) {
        this.f = cb.a(12, 1, 1073741823);
    }

    final void a(int i, int i2) {
        int size = size() - 1;
        if (i >= size) {
            this.f6387b[i] = null;
            this.f6388c[i] = null;
            this.f6386a[i] = 0;
            return;
        }
        Object[] objArr = this.f6387b;
        Object obj = objArr[size];
        objArr[i] = obj;
        Object[] objArr2 = this.f6388c;
        objArr2[i] = objArr2[size];
        objArr[size] = null;
        objArr2[size] = null;
        int[] iArr = this.f6386a;
        iArr[i] = iArr[size];
        iArr[size] = 0;
        int iA = av.a(obj) & i2;
        int iA2 = au.a(this.e, iA);
        int i3 = size + 1;
        if (iA2 == i3) {
            au.a(this.e, iA, i + 1);
            return;
        }
        while (true) {
            int i4 = iA2 - 1;
            int[] iArr2 = this.f6386a;
            int i5 = iArr2[i4];
            int i6 = i5 & i2;
            if (i6 == i3) {
                iArr2[i4] = ((i + 1) & i2) | ((~i2) & i5);
                return;
            }
            iA2 = i6;
        }
    }

    final boolean a() {
        return this.e == null;
    }

    final int b(int i) {
        int i2 = i + 1;
        if (i2 < this.g) {
            return i2;
        }
        return -1;
    }

    @NullableDecl
    final Map<K, V> b() {
        Object obj = this.e;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    final void c() {
        this.f += 32;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (a()) {
            return;
        }
        c();
        Map<K, V> mapB = b();
        if (mapB != null) {
            this.f = cb.a(size(), 3, 1073741823);
            mapB.clear();
            this.e = null;
            this.g = 0;
            return;
        }
        Arrays.fill(this.f6387b, 0, this.g, (Object) null);
        Arrays.fill(this.f6388c, 0, this.g, (Object) null);
        Object obj = this.e;
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(this.f6386a, 0, this.g, 0);
        this.g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@NullableDecl Object obj) {
        Map<K, V> mapB = b();
        return mapB != null ? mapB.containsKey(obj) : a(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(@NullableDecl Object obj) {
        Map<K, V> mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.g; i++) {
            if (n.a(obj, this.f6388c[i])) {
                return true;
            }
        }
        return false;
    }

    final int d() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<Map.Entry<K, V>> entrySet() {
        Set<Map.Entry<K, V>> set = this.i;
        if (set != null) {
            return set;
        }
        ao aoVar = new ao(this);
        this.i = aoVar;
        return aoVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final V get(@NullableDecl Object obj) {
        Map<K, V> mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iA = a(obj);
        if (iA == -1) {
            return null;
        }
        return (V) this.f6388c[iA];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set<K> keySet() {
        Set<K> set = this.h;
        if (set != null) {
            return set;
        }
        aq aqVar = new aq(this);
        this.h = aqVar;
        return aqVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V put(@NullableDecl K k, @NullableDecl V v) {
        int iMin;
        if (a()) {
            r.a(a(), "Arrays already allocated");
            int i = this.f;
            int iMax = Math.max(i + 1, 2);
            int iHighestOneBit = Integer.highestOneBit(iMax);
            if (iMax > iHighestOneBit && (iHighestOneBit = iHighestOneBit + iHighestOneBit) <= 0) {
                iHighestOneBit = 1073741824;
            }
            int iMax2 = Math.max(4, iHighestOneBit);
            this.e = au.a(iMax2);
            c(iMax2 - 1);
            this.f6386a = new int[i];
            this.f6387b = new Object[i];
            this.f6388c = new Object[i];
        }
        Map<K, V> mapB = b();
        if (mapB != null) {
            return mapB.put(k, v);
        }
        int[] iArr = this.f6386a;
        Object[] objArr = this.f6387b;
        Object[] objArr2 = this.f6388c;
        int i2 = this.g;
        int i3 = i2 + 1;
        int iA = av.a(k);
        int iF = f();
        int i4 = iA & iF;
        int iA2 = au.a(this.e, i4);
        if (iA2 != 0) {
            int i5 = ~iF;
            int i6 = iA & i5;
            int i7 = 0;
            while (true) {
                int i8 = iA2 - 1;
                int i9 = iArr[i8];
                int i10 = i9 & i5;
                if (i10 == i6 && n.a(k, objArr[i8])) {
                    V v2 = (V) objArr2[i8];
                    objArr2[i8] = v;
                    return v2;
                }
                int i11 = i9 & iF;
                i7++;
                if (i11 != 0) {
                    iA2 = i11;
                } else {
                    if (i7 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(f() + 1, 1.0f);
                        int iD = d();
                        while (iD >= 0) {
                            linkedHashMap.put(this.f6387b[iD], this.f6388c[iD]);
                            iD = b(iD);
                        }
                        this.e = linkedHashMap;
                        this.f6386a = null;
                        this.f6387b = null;
                        this.f6388c = null;
                        c();
                        return (V) linkedHashMap.put(k, v);
                    }
                    if (i3 > iF) {
                        iF = a(iF, au.b(iF), iA, i2);
                    } else {
                        iArr[i8] = (i3 & iF) | i10;
                    }
                }
            }
        } else if (i3 > iF) {
            iF = a(iF, au.b(iF), iA, i2);
        } else {
            au.a(this.e, i4, i3);
        }
        int length = this.f6386a.length;
        if (i3 > length && (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) != length) {
            this.f6386a = Arrays.copyOf(this.f6386a, iMin);
            this.f6387b = Arrays.copyOf(this.f6387b, iMin);
            this.f6388c = Arrays.copyOf(this.f6388c, iMin);
        }
        this.f6386a[i2] = (~iF) & iA;
        this.f6387b[i2] = k;
        this.f6388c[i2] = v;
        this.g = i3;
        c();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @NullableDecl
    public final V remove(@NullableDecl Object obj) {
        Map<K, V> mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        V v = (V) b(obj);
        if (v == f6385d) {
            return null;
        }
        return v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map<K, V> mapB = b();
        return mapB != null ? mapB.size() : this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection<V> values() {
        Collection<V> collection = this.j;
        if (collection != null) {
            return collection;
        }
        as asVar = new as(this);
        this.j = asVar;
        return asVar;
    }

    at(int i) {
        a(12);
    }
}
