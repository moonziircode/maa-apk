package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class as extends w<Double> implements bq<Double>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final as f5399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f5400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5401c;

    static {
        as asVar = new as();
        f5399a = asVar;
        asVar.b();
    }

    as() {
        this(new double[10], 0);
    }

    private as(double[] dArr, int i) {
        this.f5400b = dArr;
        this.f5401c = i;
    }

    private final void a(int i, double d2) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f5401c)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        double[] dArr = this.f5400b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f5400b, i, dArr2, i + 1, this.f5401c - i);
            this.f5400b = dArr2;
        }
        this.f5400b[i] = d2;
        this.f5401c++;
        this.modCount++;
    }

    private final void b(int i) {
        if (i < 0 || i >= this.f5401c) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    private final String c(int i) {
        int i2 = this.f5401c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq<Double> a(int i) {
        if (i >= this.f5401c) {
            return new as(Arrays.copyOf(this.f5400b, i), this.f5401c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(double d2) {
        a(this.f5401c, d2);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a(i, ((Double) obj).doubleValue());
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        c();
        bl.a(collection);
        if (!(collection instanceof as)) {
            return super.addAll(collection);
        }
        as asVar = (as) collection;
        int i = asVar.f5401c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5401c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f5400b;
        if (i3 > dArr.length) {
            this.f5400b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(asVar.f5400b, 0, this.f5400b, this.f5401c, asVar.f5401c);
        this.f5401c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as)) {
            return super.equals(obj);
        }
        as asVar = (as) obj;
        if (this.f5401c != asVar.f5401c) {
            return false;
        }
        double[] dArr = asVar.f5400b;
        for (int i = 0; i < this.f5401c; i++) {
            if (this.f5400b[i] != dArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        b(i);
        return Double.valueOf(this.f5400b[i]);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f5401c; i++) {
            iA = (iA * 31) + bl.a(Double.doubleToLongBits(this.f5400b[i]));
        }
        return iA;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        b(i);
        double[] dArr = this.f5400b;
        double d2 = dArr[i];
        int i2 = this.f5401c;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, i2 - i);
        }
        this.f5401c--;
        this.modCount++;
        return Double.valueOf(d2);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        for (int i = 0; i < this.f5401c; i++) {
            if (obj.equals(Double.valueOf(this.f5400b[i]))) {
                double[] dArr = this.f5400b;
                System.arraycopy(dArr, i + 1, dArr, i, this.f5401c - i);
                this.f5401c--;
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
        double[] dArr = this.f5400b;
        System.arraycopy(dArr, i2, dArr, i, this.f5401c - i2);
        this.f5401c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        c();
        b(i);
        double[] dArr = this.f5400b;
        double d2 = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5401c;
    }
}
