package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.f.j.if, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
final class Cif extends he<Double> implements je, km, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Cif f6032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f6033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6034c;

    static {
        Cif cif = new Cif(new double[0], 0);
        f6032a = cif;
        cif.b();
    }

    Cif() {
        this(new double[10], 0);
    }

    private final String b(int i) {
        int i2 = this.f6034c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void c(int i) {
        if (i < 0 || i >= this.f6034c) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    @Override // com.google.android.gms.f.j.je
    public final /* synthetic */ je a(int i) {
        if (i >= this.f6034c) {
            return new Cif(Arrays.copyOf(this.f6033b, i), this.f6034c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(double d2) {
        a();
        int i = this.f6034c;
        double[] dArr = this.f6033b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f6033b = dArr2;
        }
        double[] dArr3 = this.f6033b;
        int i2 = this.f6034c;
        this.f6034c = i2 + 1;
        dArr3[i2] = d2;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        if (i < 0 || i > (i2 = this.f6034c)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        double[] dArr = this.f6033b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f6033b, i, dArr2, i + 1, this.f6034c - i);
            this.f6033b = dArr2;
        }
        this.f6033b[i] = dDoubleValue;
        this.f6034c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Double> collection) {
        a();
        jf.a(collection);
        if (!(collection instanceof Cif)) {
            return super.addAll(collection);
        }
        Cif cif = (Cif) collection;
        int i = cif.f6034c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f6034c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f6033b;
        if (i3 > dArr.length) {
            this.f6033b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(cif.f6033b, 0, this.f6033b, this.f6034c, cif.f6034c);
        this.f6034c = i3;
        this.modCount++;
        return true;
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
        if (!(obj instanceof Cif)) {
            return super.equals(obj);
        }
        Cif cif = (Cif) obj;
        if (this.f6034c != cif.f6034c) {
            return false;
        }
        double[] dArr = cif.f6033b;
        for (int i = 0; i < this.f6034c; i++) {
            if (Double.doubleToLongBits(this.f6033b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        c(i);
        return Double.valueOf(this.f6033b[i]);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f6034c; i++) {
            iA = (iA * 31) + jf.a(Double.doubleToLongBits(this.f6033b[i]));
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int i = this.f6034c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f6033b[i2] == dDoubleValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        c(i);
        double[] dArr = this.f6033b;
        double d2 = dArr[i];
        if (i < this.f6034c - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (r3 - i) - 1);
        }
        this.f6034c--;
        this.modCount++;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f6033b;
        System.arraycopy(dArr, i2, dArr, i, this.f6034c - i2);
        this.f6034c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        double dDoubleValue = ((Double) obj).doubleValue();
        a();
        c(i);
        double[] dArr = this.f6033b;
        double d2 = dArr[i];
        dArr[i] = dDoubleValue;
        return Double.valueOf(d2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6034c;
    }

    private Cif(double[] dArr, int i) {
        this.f6033b = dArr;
        this.f6034c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Double) obj).doubleValue());
        return true;
    }
}
