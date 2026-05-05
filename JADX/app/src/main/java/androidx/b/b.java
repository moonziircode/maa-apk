package androidx.b;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b<E> implements Collection<E>, Set<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f771c = new int[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object[] f772d = new Object[0];
    private static Object[] e;
    private static int f;
    private static Object[] g;
    private static int h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Object[] f773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f774b;
    private int[] i;
    private f<E, E> j;

    private int a(Object obj, int i) {
        int i2 = this.f774b;
        if (i2 == 0) {
            return -1;
        }
        int iA = c.a(this.i, i2, i);
        if (iA < 0 || obj.equals(this.f773a[iA])) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.i[i3] == i) {
            if (obj.equals(this.f773a[i3])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.i[i4] == i; i4--) {
            if (obj.equals(this.f773a[i4])) {
                return i4;
            }
        }
        return ~i3;
    }

    private int a() {
        int i = this.f774b;
        if (i == 0) {
            return -1;
        }
        int iA = c.a(this.i, i, 0);
        if (iA < 0 || this.f773a[iA] == null) {
            return iA;
        }
        int i2 = iA + 1;
        while (i2 < i && this.i[i2] == 0) {
            if (this.f773a[i2] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iA - 1; i3 >= 0 && this.i[i3] == 0; i3--) {
            if (this.f773a[i3] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    private void d(int i) {
        if (i == 8) {
            synchronized (b.class) {
                Object[] objArr = g;
                if (objArr != null) {
                    this.f773a = objArr;
                    g = (Object[]) objArr[0];
                    this.i = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    h--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (b.class) {
                Object[] objArr2 = e;
                if (objArr2 != null) {
                    this.f773a = objArr2;
                    e = (Object[]) objArr2[0];
                    this.i = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    f--;
                    return;
                }
            }
        }
        this.i = new int[i];
        this.f773a = new Object[i];
    }

    private static void a(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (b.class) {
                if (h < 10) {
                    objArr[0] = g;
                    objArr[1] = iArr;
                    for (int i2 = i - 1; i2 >= 2; i2--) {
                        objArr[i2] = null;
                    }
                    g = objArr;
                    h++;
                }
            }
            return;
        }
        if (iArr.length == 4) {
            synchronized (b.class) {
                if (f < 10) {
                    objArr[0] = e;
                    objArr[1] = iArr;
                    for (int i3 = i - 1; i3 >= 2; i3--) {
                        objArr[i3] = null;
                    }
                    e = objArr;
                    f++;
                }
            }
        }
    }

    public b() {
        this(0);
    }

    public b(int i) {
        if (i == 0) {
            this.i = f771c;
            this.f773a = f772d;
        } else {
            d(i);
        }
        this.f774b = 0;
    }

    @Override // java.util.Collection, java.util.Set
    public void clear() {
        int i = this.f774b;
        if (i != 0) {
            a(this.i, this.f773a, i);
            this.i = f771c;
            this.f773a = f772d;
            this.f774b = 0;
        }
    }

    public void a(int i) {
        int[] iArr = this.i;
        if (iArr.length < i) {
            Object[] objArr = this.f773a;
            d(i);
            int i2 = this.f774b;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.i, 0, i2);
                System.arraycopy(objArr, 0, this.f773a, 0, this.f774b);
            }
            a(iArr, objArr, this.f774b);
        }
    }

    @Override // java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return a(obj) >= 0;
    }

    public int a(Object obj) {
        return obj == null ? a() : a(obj, obj.hashCode());
    }

    public E b(int i) {
        return (E) this.f773a[i];
    }

    @Override // java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f774b <= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean add(E e2) {
        int i;
        int iA;
        if (e2 == null) {
            iA = a();
            i = 0;
        } else {
            int iHashCode = e2.hashCode();
            i = iHashCode;
            iA = a(e2, iHashCode);
        }
        if (iA >= 0) {
            return false;
        }
        int i2 = ~iA;
        int i3 = this.f774b;
        int[] iArr = this.i;
        if (i3 >= iArr.length) {
            int i4 = 4;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 >= 4) {
                i4 = 8;
            }
            Object[] objArr = this.f773a;
            d(i4);
            int[] iArr2 = this.i;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.f773a, 0, objArr.length);
            }
            a(iArr, objArr, this.f774b);
        }
        int i5 = this.f774b;
        if (i2 < i5) {
            int[] iArr3 = this.i;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.f773a;
            System.arraycopy(objArr2, i2, objArr2, i6, this.f774b - i2);
        }
        this.i[i2] = i;
        this.f773a[i2] = e2;
        this.f774b++;
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iA = a(obj);
        if (iA < 0) {
            return false;
        }
        c(iA);
        return true;
    }

    public E c(int i) {
        Object[] objArr = this.f773a;
        E e2 = (E) objArr[i];
        int i2 = this.f774b;
        if (i2 <= 1) {
            a(this.i, objArr, i2);
            this.i = f771c;
            this.f773a = f772d;
            this.f774b = 0;
        } else {
            int[] iArr = this.i;
            if (iArr.length > 8 && i2 < iArr.length / 3) {
                d(i2 > 8 ? i2 + (i2 >> 1) : 8);
                this.f774b--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.i, 0, i);
                    System.arraycopy(objArr, 0, this.f773a, 0, i);
                }
                int i3 = this.f774b;
                if (i < i3) {
                    int i4 = i + 1;
                    System.arraycopy(iArr, i4, this.i, i, i3 - i);
                    System.arraycopy(objArr, i4, this.f773a, i, this.f774b - i);
                }
            } else {
                int i5 = i2 - 1;
                this.f774b = i5;
                if (i < i5) {
                    int i6 = i + 1;
                    System.arraycopy(iArr, i6, iArr, i, i5 - i);
                    Object[] objArr2 = this.f773a;
                    System.arraycopy(objArr2, i6, objArr2, i, this.f774b - i);
                }
                this.f773a[this.f774b] = null;
            }
        }
        return e2;
    }

    @Override // java.util.Collection, java.util.Set
    public int size() {
        return this.f774b;
    }

    @Override // java.util.Collection, java.util.Set
    public Object[] toArray() {
        int i = this.f774b;
        Object[] objArr = new Object[i];
        System.arraycopy(this.f773a, 0, objArr, 0, i);
        return objArr;
    }

    @Override // java.util.Collection, java.util.Set
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.f774b) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.f774b));
        }
        System.arraycopy(this.f773a, 0, tArr, 0, this.f774b);
        int length = tArr.length;
        int i = this.f774b;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            for (int i = 0; i < this.f774b; i++) {
                try {
                    if (!set.contains(b(i))) {
                        return false;
                    }
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        int[] iArr = this.i;
        int i = this.f774b;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f774b * 14);
        sb.append('{');
        for (int i = 0; i < this.f774b; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            E eB = b(i);
            if (eB != this) {
                sb.append(eB);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    private f<E, E> b() {
        if (this.j == null) {
            this.j = new f<E, E>() { // from class: androidx.b.b.1
                @Override // androidx.b.f
                protected int a() {
                    return b.this.f774b;
                }

                @Override // androidx.b.f
                protected Object a(int i, int i2) {
                    return b.this.f773a[i];
                }

                @Override // androidx.b.f
                protected int a(Object obj) {
                    return b.this.a(obj);
                }

                @Override // androidx.b.f
                protected int b(Object obj) {
                    return b.this.a(obj);
                }

                @Override // androidx.b.f
                protected Map<E, E> b() {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.b.f
                protected void a(E e2, E e3) {
                    b.this.add(e2);
                }

                @Override // androidx.b.f
                protected E a(int i, E e2) {
                    throw new UnsupportedOperationException("not a map");
                }

                @Override // androidx.b.f
                protected void a(int i) {
                    b.this.c(i);
                }

                @Override // androidx.b.f
                protected void c() {
                    b.this.clear();
                }
            };
        }
        return this.j;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator<E> iterator() {
        return b().e().iterator();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean containsAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends E> collection) {
        a(this.f774b + collection.size());
        Iterator<? extends E> it = collection.iterator();
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.f774b - 1; i >= 0; i--) {
            if (!collection.contains(this.f773a[i])) {
                c(i);
                z = true;
            }
        }
        return z;
    }
}
