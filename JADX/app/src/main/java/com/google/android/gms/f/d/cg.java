package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class cg extends w<Long> implements bq<Long>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final cg f5477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long[] f5478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5479c;

    static {
        cg cgVar = new cg();
        f5477a = cgVar;
        cgVar.b();
    }

    cg() {
        this(new long[10], 0);
    }

    private cg(long[] jArr, int i) {
        this.f5478b = jArr;
        this.f5479c = i;
    }

    private final void a(int i, long j) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f5479c)) {
            throw new IndexOutOfBoundsException(d(i));
        }
        long[] jArr = this.f5478b;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.f5478b, i, jArr2, i + 1, this.f5479c - i);
            this.f5478b = jArr2;
        }
        this.f5478b[i] = j;
        this.f5479c++;
        this.modCount++;
    }

    private final void c(int i) {
        if (i < 0 || i >= this.f5479c) {
            throw new IndexOutOfBoundsException(d(i));
        }
    }

    public static cg d() {
        return f5477a;
    }

    private final String d(int i) {
        int i2 = this.f5479c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq<Long> a(int i) {
        if (i >= this.f5479c) {
            return new cg(Arrays.copyOf(this.f5478b, i), this.f5479c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(long j) {
        a(this.f5479c, j);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a(i, ((Long) obj).longValue());
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Long> collection) {
        c();
        bl.a(collection);
        if (!(collection instanceof cg)) {
            return super.addAll(collection);
        }
        cg cgVar = (cg) collection;
        int i = cgVar.f5479c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5479c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        long[] jArr = this.f5478b;
        if (i3 > jArr.length) {
            this.f5478b = Arrays.copyOf(jArr, i3);
        }
        System.arraycopy(cgVar.f5478b, 0, this.f5478b, this.f5479c, cgVar.f5479c);
        this.f5479c = i3;
        this.modCount++;
        return true;
    }

    public final long b(int i) {
        c(i);
        return this.f5478b[i];
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cg)) {
            return super.equals(obj);
        }
        cg cgVar = (cg) obj;
        if (this.f5479c != cgVar.f5479c) {
            return false;
        }
        long[] jArr = cgVar.f5478b;
        for (int i = 0; i < this.f5479c; i++) {
            if (this.f5478b[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Long.valueOf(b(i));
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f5479c; i++) {
            iA = (iA * 31) + bl.a(this.f5478b[i]);
        }
        return iA;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        c(i);
        long[] jArr = this.f5478b;
        long j = jArr[i];
        int i2 = this.f5479c;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, i2 - i);
        }
        this.f5479c--;
        this.modCount++;
        return Long.valueOf(j);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        for (int i = 0; i < this.f5479c; i++) {
            if (obj.equals(Long.valueOf(this.f5478b[i]))) {
                long[] jArr = this.f5478b;
                System.arraycopy(jArr, i + 1, jArr, i, this.f5479c - i);
                this.f5479c--;
                this.modCount++;
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f5478b;
        System.arraycopy(jArr, i2, jArr, i, this.f5479c - i2);
        this.f5479c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        c();
        c(i);
        long[] jArr = this.f5478b;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5479c;
    }
}
