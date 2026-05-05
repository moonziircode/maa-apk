package com.google.b;

import com.google.b.aa;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class z extends c<Integer> implements aa.g, bb, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z f9135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f9136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9137c;

    static {
        z zVar = new z(new int[0], 0);
        f9135a = zVar;
        zVar.b();
    }

    public static z d() {
        return f9135a;
    }

    z() {
        this(new int[10], 0);
    }

    private z(int[] iArr, int i) {
        this.f9136b = iArr;
        this.f9137c = i;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f9136b;
        System.arraycopy(iArr, i2, iArr, i, this.f9137c - i2);
        this.f9137c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return super.equals(obj);
        }
        z zVar = (z) obj;
        if (this.f9137c != zVar.f9137c) {
            return false;
        }
        int[] iArr = zVar.f9136b;
        for (int i = 0; i < this.f9137c; i++) {
            if (this.f9136b[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.f9137c; i2++) {
            i = (i * 31) + this.f9136b[i2];
        }
        return i;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public aa.g e(int i) {
        if (i < this.f9137c) {
            throw new IllegalArgumentException();
        }
        return new z(Arrays.copyOf(this.f9136b, i), this.f9137c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get(int i) {
        return Integer.valueOf(c(i));
    }

    @Override // com.google.b.aa.g
    public int c(int i) {
        g(i);
        return this.f9136b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f9136b[i] == iIntValue) {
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
        return this.f9137c;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer set(int i, Integer num) {
        return Integer.valueOf(a(i, num.intValue()));
    }

    public int a(int i, int i2) {
        c();
        g(i);
        int[] iArr = this.f9136b;
        int i3 = iArr[i];
        iArr[i] = i2;
        return i3;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        d(num.intValue());
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Integer num) {
        b(i, num.intValue());
    }

    @Override // com.google.b.aa.g
    public void d(int i) {
        c();
        int i2 = this.f9137c;
        int[] iArr = this.f9136b;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.f9136b = iArr2;
        }
        int[] iArr3 = this.f9136b;
        int i3 = this.f9137c;
        this.f9137c = i3 + 1;
        iArr3[i3] = i;
    }

    private void b(int i, int i2) {
        int i3;
        c();
        if (i < 0 || i > (i3 = this.f9137c)) {
            throw new IndexOutOfBoundsException(h(i));
        }
        int[] iArr = this.f9136b;
        if (i3 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i3 - i);
        } else {
            int[] iArr2 = new int[((i3 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.f9136b, i, iArr2, i + 1, this.f9137c - i);
            this.f9136b = iArr2;
        }
        this.f9136b[i] = i2;
        this.f9137c++;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        c();
        aa.a(collection);
        if (!(collection instanceof z)) {
            return super.addAll(collection);
        }
        z zVar = (z) collection;
        int i = zVar.f9137c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9137c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArr = this.f9136b;
        if (i3 > iArr.length) {
            this.f9136b = Arrays.copyOf(iArr, i3);
        }
        System.arraycopy(zVar.f9136b, 0, this.f9136b, this.f9137c, zVar.f9137c);
        this.f9137c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i) {
        c();
        g(i);
        int[] iArr = this.f9136b;
        int i2 = iArr[i];
        if (i < this.f9137c - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (r2 - i) - 1);
        }
        this.f9137c--;
        this.modCount++;
        return Integer.valueOf(i2);
    }

    private void g(int i) {
        if (i < 0 || i >= this.f9137c) {
            throw new IndexOutOfBoundsException(h(i));
        }
    }

    private String h(int i) {
        return "Index:" + i + ", Size:" + this.f9137c;
    }
}
