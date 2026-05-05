package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class iy extends he<Integer> implements jc, km, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final iy f6061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f6062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6063c;

    static {
        iy iyVar = new iy(new int[0], 0);
        f6061a = iyVar;
        iyVar.b();
    }

    iy() {
        this(new int[10], 0);
    }

    public static iy d() {
        return f6061a;
    }

    private final String e(int i) {
        int i2 = this.f6063c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void f(int i) {
        if (i < 0 || i >= this.f6063c) {
            throw new IndexOutOfBoundsException(e(i));
        }
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        a();
        if (i < 0 || i > (i2 = this.f6063c)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        int[] iArr = this.f6062b;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f6062b, i, iArr2, i + 1, this.f6063c - i);
            this.f6062b = iArr2;
        }
        this.f6062b[i] = iIntValue;
        this.f6063c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        a();
        jf.a(collection);
        if (!(collection instanceof iy)) {
            return super.addAll(collection);
        }
        iy iyVar = (iy) collection;
        int i = iyVar.f6063c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f6063c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f6062b;
        if (i3 > iArr.length) {
            this.f6062b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(iyVar.f6062b, 0, this.f6062b, this.f6063c, iyVar.f6063c);
        this.f6063c = i3;
        this.modCount++;
        return true;
    }

    public final int b(int i) {
        f(i);
        return this.f6062b[i];
    }

    @Override // com.google.android.gms.f.j.je
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final jc a(int i) {
        if (i >= this.f6063c) {
            return new iy(Arrays.copyOf(this.f6062b, i), this.f6063c);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        a();
        int i2 = this.f6063c;
        int[] iArr = this.f6062b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f6062b = iArr2;
        }
        int[] iArr3 = this.f6062b;
        int i3 = this.f6063c;
        this.f6063c = i3 + 1;
        iArr3[i3] = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy)) {
            return super.equals(obj);
        }
        iy iyVar = (iy) obj;
        if (this.f6063c != iyVar.f6063c) {
            return false;
        }
        int[] iArr = iyVar.f6062b;
        for (int i = 0; i < this.f6063c; i++) {
            if (this.f6062b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        f(i);
        return Integer.valueOf(this.f6062b[i]);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f6063c; i2++) {
            i = (i * 31) + this.f6062b[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f6063c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f6062b[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        f(i);
        int[] iArr = this.f6062b;
        int i2 = iArr[i];
        if (i < this.f6063c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.f6063c--;
        this.modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f6062b;
        System.arraycopy(iArr, i2, iArr, i, this.f6063c - i2);
        this.f6063c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        a();
        f(i);
        int[] iArr = this.f6062b;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6063c;
    }

    private iy(int[] iArr, int i) {
        this.f6062b = iArr;
        this.f6063c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }
}
