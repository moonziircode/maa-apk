package com.google.b;

import com.google.b.aa;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class m extends c<Double> implements aa.b, bb, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f9083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f9084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9085c;

    static {
        m mVar = new m(new double[0], 0);
        f9083a = mVar;
        mVar.b();
    }

    m() {
        this(new double[10], 0);
    }

    private m(double[] dArr, int i) {
        this.f9084b = dArr;
        this.f9085c = i;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f9084b;
        System.arraycopy(dArr, i2, dArr, i, this.f9085c - i2);
        this.f9085c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return super.equals(obj);
        }
        m mVar = (m) obj;
        if (this.f9085c != mVar.f9085c) {
            return false;
        }
        double[] dArr = mVar.f9084b;
        for (int i = 0; i < this.f9085c; i++) {
            if (Double.doubleToLongBits(this.f9084b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f9085c; i++) {
            iA = (iA * 31) + aa.a(Double.doubleToLongBits(this.f9084b[i]));
        }
        return iA;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public aa.b e(int i) {
        if (i < this.f9085c) {
            throw new IllegalArgumentException();
        }
        return new m(Arrays.copyOf(this.f9084b, i), this.f9085c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Double get(int i) {
        return Double.valueOf(c(i));
    }

    public double c(int i) {
        f(i);
        return this.f9084b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f9084b[i] == dDoubleValue) {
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
        return this.f9085c;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Double set(int i, Double d2) {
        return Double.valueOf(a(i, d2.doubleValue()));
    }

    public double a(int i, double d2) {
        c();
        f(i);
        double[] dArr = this.f9084b;
        double d3 = dArr[i];
        dArr[i] = d2;
        return d3;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d2) {
        a(d2.doubleValue());
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Double d2) {
        b(i, d2.doubleValue());
    }

    public void a(double d2) {
        c();
        int i = this.f9085c;
        double[] dArr = this.f9084b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f9084b = dArr2;
        }
        double[] dArr3 = this.f9084b;
        int i2 = this.f9085c;
        this.f9085c = i2 + 1;
        dArr3[i2] = d2;
    }

    private void b(int i, double d2) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f9085c)) {
            throw new IndexOutOfBoundsException(g(i));
        }
        double[] dArr = this.f9084b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f9084b, i, dArr2, i + 1, this.f9085c - i);
            this.f9084b = dArr2;
        }
        this.f9084b[i] = d2;
        this.f9085c++;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        c();
        aa.a(collection);
        if (!(collection instanceof m)) {
            return super.addAll(collection);
        }
        m mVar = (m) collection;
        int i = mVar.f9085c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9085c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f9084b;
        if (i3 > dArr.length) {
            this.f9084b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(mVar.f9084b, 0, this.f9084b, this.f9085c, mVar.f9085c);
        this.f9085c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Double remove(int i) {
        c();
        f(i);
        double[] dArr = this.f9084b;
        double d2 = dArr[i];
        if (i < this.f9085c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.f9085c--;
        this.modCount++;
        return Double.valueOf(d2);
    }

    private void f(int i) {
        if (i < 0 || i >= this.f9085c) {
            throw new IndexOutOfBoundsException(g(i));
        }
    }

    private String g(int i) {
        return "Index:" + i + ", Size:" + this.f9085c;
    }
}
