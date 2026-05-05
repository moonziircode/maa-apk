package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class jt extends he<Long> implements jd, km, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final jt f6083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f6084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6085c;

    static {
        jt jtVar = new jt(new long[0], 0);
        f6083a = jtVar;
        jtVar.b();
    }

    jt() {
        this(new long[10], 0);
    }

    public static jt d() {
        return f6083a;
    }

    private final String d(int i) {
        int i2 = this.f6085c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void e(int i) {
        if (i < 0 || i >= this.f6085c) {
            throw new IndexOutOfBoundsException(d(i));
        }
    }

    public final void a(long j) {
        a();
        int i = this.f6085c;
        long[] jArr = this.f6084b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f6084b = jArr2;
        }
        long[] jArr3 = this.f6084b;
        int i2 = this.f6085c;
        this.f6085c = i2 + 1;
        jArr3[i2] = j;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        a();
        if (i < 0 || i > (i2 = this.f6085c)) {
            throw new IndexOutOfBoundsException(d(i));
        }
        long[] jArr = this.f6084b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f6084b, i, jArr2, i + 1, this.f6085c - i);
            this.f6084b = jArr2;
        }
        this.f6084b[i] = jLongValue;
        this.f6085c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        a();
        jf.a(collection);
        if (!(collection instanceof jt)) {
            return super.addAll(collection);
        }
        jt jtVar = (jt) collection;
        int i = jtVar.f6085c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f6085c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f6084b;
        if (i3 > jArr.length) {
            this.f6084b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(jtVar.f6084b, 0, this.f6084b, this.f6085c, jtVar.f6085c);
        this.f6085c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.f.j.jd
    public final long b(int i) {
        e(i);
        return this.f6084b[i];
    }

    @Override // com.google.android.gms.f.j.je
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final jd a(int i) {
        if (i >= this.f6085c) {
            return new jt(Arrays.copyOf(this.f6084b, i), this.f6085c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt)) {
            return super.equals(obj);
        }
        jt jtVar = (jt) obj;
        if (this.f6085c != jtVar.f6085c) {
            return false;
        }
        long[] jArr = jtVar.f6084b;
        for (int i = 0; i < this.f6085c; i++) {
            if (this.f6084b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        e(i);
        return Long.valueOf(this.f6084b[i]);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f6085c; i++) {
            iA = (iA * 31) + jf.a(this.f6084b[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.f6085c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f6084b[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        e(i);
        long[] jArr = this.f6084b;
        long j = jArr[i];
        if (i < this.f6085c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.f6085c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f6084b;
        System.arraycopy(jArr, i2, jArr, i, this.f6085c - i2);
        this.f6085c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        a();
        e(i);
        long[] jArr = this.f6084b;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6085c;
    }

    private jt(long[] jArr, int i) {
        this.f6084b = jArr;
        this.f6085c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Long) obj).longValue());
        return true;
    }
}
