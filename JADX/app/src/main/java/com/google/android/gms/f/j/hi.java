package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class hi extends he<Boolean> implements je, km, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final hi f6006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f6007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6008c;

    static {
        hi hiVar = new hi(new boolean[0], 0);
        f6006a = hiVar;
        hiVar.b();
    }

    hi() {
        this(new boolean[10], 0);
    }

    private final String b(int i) {
        int i2 = this.f6008c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void c(int i) {
        if (i < 0 || i >= this.f6008c) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    @Override // com.google.android.gms.f.j.je
    public final /* synthetic */ je a(int i) {
        if (i >= this.f6008c) {
            return new hi(Arrays.copyOf(this.f6007b, i), this.f6008c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(boolean z) {
        a();
        int i = this.f6008c;
        boolean[] zArr = this.f6007b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f6007b = zArr2;
        }
        boolean[] zArr3 = this.f6007b;
        int i2 = this.f6008c;
        this.f6008c = i2 + 1;
        zArr3[i2] = z;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        if (i < 0 || i > (i2 = this.f6008c)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        boolean[] zArr = this.f6007b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f6007b, i, zArr2, i + 1, this.f6008c - i);
            this.f6007b = zArr2;
        }
        this.f6007b[i] = zBooleanValue;
        this.f6008c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        a();
        jf.a(collection);
        if (!(collection instanceof hi)) {
            return super.addAll(collection);
        }
        hi hiVar = (hi) collection;
        int i = hiVar.f6008c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f6008c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f6007b;
        if (i3 > zArr.length) {
            this.f6007b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(hiVar.f6007b, 0, this.f6007b, this.f6008c, hiVar.f6008c);
        this.f6008c = i3;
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
        if (!(obj instanceof hi)) {
            return super.equals(obj);
        }
        hi hiVar = (hi) obj;
        if (this.f6008c != hiVar.f6008c) {
            return false;
        }
        boolean[] zArr = hiVar.f6007b;
        for (int i = 0; i < this.f6008c; i++) {
            if (this.f6007b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        c(i);
        return Boolean.valueOf(this.f6007b[i]);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f6008c; i++) {
            iA = (iA * 31) + jf.a(this.f6007b[i]);
        }
        return iA;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int i = this.f6008c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f6007b[i2] == zBooleanValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        c(i);
        boolean[] zArr = this.f6007b;
        boolean z = zArr[i];
        if (i < this.f6008c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.f6008c--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f6007b;
        System.arraycopy(zArr, i2, zArr, i, this.f6008c - i2);
        this.f6008c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        a();
        c(i);
        boolean[] zArr = this.f6007b;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6008c;
    }

    private hi(boolean[] zArr, int i) {
        this.f6007b = zArr;
        this.f6008c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Boolean) obj).booleanValue());
        return true;
    }
}
