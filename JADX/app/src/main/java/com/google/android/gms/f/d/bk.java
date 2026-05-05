package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class bk extends w<Integer> implements bq<Integer>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bk f5449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f5450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5451c;

    static {
        bk bkVar = new bk();
        f5449a = bkVar;
        bkVar.b();
    }

    bk() {
        this(new int[10], 0);
    }

    private bk(int[] iArr, int i) {
        this.f5450b = iArr;
        this.f5451c = i;
    }

    private final void a(int i, int i2) {
        int i3;
        c();
        if (i < 0 || i > (i3 = this.f5451c)) {
            throw new IndexOutOfBoundsException(e(i));
        }
        int[] iArr = this.f5450b;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f5450b, i, iArr2, i + 1, this.f5451c - i);
            this.f5450b = iArr2;
        }
        this.f5450b[i] = i2;
        this.f5451c++;
        this.modCount++;
    }

    public static bk d() {
        return f5449a;
    }

    private final void d(int i) {
        if (i < 0 || i >= this.f5451c) {
            throw new IndexOutOfBoundsException(e(i));
        }
    }

    private final String e(int i) {
        int i2 = this.f5451c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq<Integer> a(int i) {
        if (i >= this.f5451c) {
            return new bk(Arrays.copyOf(this.f5450b, i), this.f5451c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a(i, ((Integer) obj).intValue());
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Integer> collection) {
        c();
        bl.a(collection);
        if (!(collection instanceof bk)) {
            return super.addAll(collection);
        }
        bk bkVar = (bk) collection;
        int i = bkVar.f5451c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5451c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f5450b;
        if (i3 > iArr.length) {
            this.f5450b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(bkVar.f5450b, 0, this.f5450b, this.f5451c, bkVar.f5451c);
        this.f5451c = i3;
        this.modCount++;
        return true;
    }

    public final int b(int i) {
        d(i);
        return this.f5450b[i];
    }

    public final void c(int i) {
        a(this.f5451c, i);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bk)) {
            return super.equals(obj);
        }
        bk bkVar = (bk) obj;
        if (this.f5451c != bkVar.f5451c) {
            return false;
        }
        int[] iArr = bkVar.f5450b;
        for (int i = 0; i < this.f5451c; i++) {
            if (this.f5450b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        return Integer.valueOf(b(i));
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f5451c; i2++) {
            i = (i * 31) + this.f5450b[i2];
        }
        return i;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        d(i);
        int[] iArr = this.f5450b;
        int i2 = iArr[i];
        int i3 = this.f5451c;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, i3 - i);
        }
        this.f5451c--;
        this.modCount++;
        return Integer.valueOf(i2);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        for (int i = 0; i < this.f5451c; i++) {
            if (obj.equals(Integer.valueOf(this.f5450b[i]))) {
                int[] iArr = this.f5450b;
                System.arraycopy(iArr, i + 1, iArr, i, this.f5451c - i);
                this.f5451c--;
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
        int[] iArr = this.f5450b;
        System.arraycopy(iArr, i2, iArr, i, this.f5451c - i2);
        this.f5451c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        c();
        d(i);
        int[] iArr = this.f5450b;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5451c;
    }
}
