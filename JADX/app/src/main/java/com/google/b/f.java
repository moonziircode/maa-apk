package com.google.b;

import com.google.b.aa;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class f extends c<Boolean> implements aa.a, bb, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f9051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9052c;

    static {
        f fVar = new f(new boolean[0], 0);
        f9050a = fVar;
        fVar.b();
    }

    f() {
        this(new boolean[10], 0);
    }

    private f(boolean[] zArr, int i) {
        this.f9051b = zArr;
        this.f9052c = i;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f9051b;
        System.arraycopy(zArr, i2, zArr, i, this.f9052c - i2);
        this.f9052c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return super.equals(obj);
        }
        f fVar = (f) obj;
        if (this.f9052c != fVar.f9052c) {
            return false;
        }
        boolean[] zArr = fVar.f9051b;
        for (int i = 0; i < this.f9052c; i++) {
            if (this.f9051b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f9052c; i++) {
            iA = (iA * 31) + aa.a(this.f9051b[i]);
        }
        return iA;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public aa.a e(int i) {
        if (i < this.f9052c) {
            throw new IllegalArgumentException();
        }
        return new f(Arrays.copyOf(this.f9051b, i), this.f9052c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i) {
        return Boolean.valueOf(c(i));
    }

    public boolean c(int i) {
        f(i);
        return this.f9051b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f9051b[i] == zBooleanValue) {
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
        return this.f9052c;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i, Boolean bool) {
        return Boolean.valueOf(a(i, bool.booleanValue()));
    }

    public boolean a(int i, boolean z) {
        c();
        f(i);
        boolean[] zArr = this.f9051b;
        boolean z2 = zArr[i];
        zArr[i] = z;
        return z2;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        a(bool.booleanValue());
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Boolean bool) {
        b(i, bool.booleanValue());
    }

    public void a(boolean z) {
        c();
        int i = this.f9052c;
        boolean[] zArr = this.f9051b;
        if (i == zArr.length) {
            boolean[] zArr2 = new boolean[((i * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            this.f9051b = zArr2;
        }
        boolean[] zArr3 = this.f9051b;
        int i2 = this.f9052c;
        this.f9052c = i2 + 1;
        zArr3[i2] = z;
    }

    private void b(int i, boolean z) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f9052c)) {
            throw new IndexOutOfBoundsException(g(i));
        }
        boolean[] zArr = this.f9051b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f9051b, i, zArr2, i + 1, this.f9052c - i);
            this.f9051b = zArr2;
        }
        this.f9051b[i] = z;
        this.f9052c++;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        c();
        aa.a(collection);
        if (!(collection instanceof f)) {
            return super.addAll(collection);
        }
        f fVar = (f) collection;
        int i = fVar.f9052c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9052c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f9051b;
        if (i3 > zArr.length) {
            this.f9051b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(fVar.f9051b, 0, this.f9051b, this.f9052c, fVar.f9052c);
        this.f9052c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i) {
        c();
        f(i);
        boolean[] zArr = this.f9051b;
        boolean z = zArr[i];
        if (i < this.f9052c - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, (r2 - i) - 1);
        }
        this.f9052c--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    private void f(int i) {
        if (i < 0 || i >= this.f9052c) {
            throw new IndexOutOfBoundsException(g(i));
        }
    }

    private String g(int i) {
        return "Index:" + i + ", Size:" + this.f9052c;
    }
}
