package com.google.b;

import com.google.b.aa;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ai extends c<Long> implements aa.i, bb, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ai f8939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f8940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8941c;

    static {
        ai aiVar = new ai(new long[0], 0);
        f8939a = aiVar;
        aiVar.b();
    }

    ai() {
        this(new long[10], 0);
    }

    private ai(long[] jArr, int i) {
        this.f8940b = jArr;
        this.f8941c = i;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f8940b;
        System.arraycopy(jArr, i2, jArr, i, this.f8941c - i2);
        this.f8941c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai)) {
            return super.equals(obj);
        }
        ai aiVar = (ai) obj;
        if (this.f8941c != aiVar.f8941c) {
            return false;
        }
        long[] jArr = aiVar.f8940b;
        for (int i = 0; i < this.f8941c; i++) {
            if (this.f8940b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f8941c; i++) {
            iA = (iA * 31) + aa.a(this.f8940b[i]);
        }
        return iA;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public aa.i e(int i) {
        if (i < this.f8941c) {
            throw new IllegalArgumentException();
        }
        return new ai(Arrays.copyOf(this.f8940b, i), this.f8941c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Long get(int i) {
        return Long.valueOf(c(i));
    }

    public long c(int i) {
        f(i);
        return this.f8940b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f8940b[i] == jLongValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8941c;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long set(int i, Long l) {
        return Long.valueOf(a(i, l.longValue()));
    }

    public long a(int i, long j) {
        c();
        f(i);
        long[] jArr = this.f8940b;
        long j2 = jArr[i];
        jArr[i] = j;
        return j2;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l) {
        a(l.longValue());
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Long l) {
        b(i, l.longValue());
    }

    public void a(long j) {
        c();
        int i = this.f8941c;
        long[] jArr = this.f8940b;
        if (i == jArr.length) {
            long[] jArr2 = new long[((i * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.f8940b = jArr2;
        }
        long[] jArr3 = this.f8940b;
        int i2 = this.f8941c;
        this.f8941c = i2 + 1;
        jArr3[i2] = j;
    }

    private void b(int i, long j) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f8941c)) {
            throw new IndexOutOfBoundsException(g(i));
        }
        long[] jArr = this.f8940b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f8940b, i, jArr2, i + 1, this.f8941c - i);
            this.f8940b = jArr2;
        }
        this.f8940b[i] = j;
        this.f8941c++;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        c();
        aa.a(collection);
        if (!(collection instanceof ai)) {
            return super.addAll(collection);
        }
        ai aiVar = (ai) collection;
        int i = aiVar.f8941c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f8941c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f8940b;
        if (i3 > jArr.length) {
            this.f8940b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(aiVar.f8940b, 0, this.f8940b, this.f8941c, aiVar.f8941c);
        this.f8941c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Long remove(int i) {
        c();
        f(i);
        long[] jArr = this.f8940b;
        long j = jArr[i];
        if (i < this.f8941c - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (r3 - i) - 1);
        }
        this.f8941c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    private void f(int i) {
        if (i < 0 || i >= this.f8941c) {
            throw new IndexOutOfBoundsException(g(i));
        }
    }

    private String g(int i) {
        return "Index:" + i + ", Size:" + this.f8941c;
    }
}
