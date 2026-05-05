package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class aa extends w<Boolean> implements bq<Boolean>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final aa f5361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean[] f5362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5363c;

    static {
        aa aaVar = new aa();
        f5361a = aaVar;
        aaVar.b();
    }

    aa() {
        this(new boolean[10], 0);
    }

    private aa(boolean[] zArr, int i) {
        this.f5362b = zArr;
        this.f5363c = i;
    }

    private final void a(int i, boolean z) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f5363c)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        boolean[] zArr = this.f5362b;
        if (i2 < zArr.length) {
            System.arraycopy(zArr, i, zArr, i + 1, i2 - i);
        } else {
            boolean[] zArr2 = new boolean[((i2 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i);
            System.arraycopy(this.f5362b, i, zArr2, i + 1, this.f5363c - i);
            this.f5362b = zArr2;
        }
        this.f5362b[i] = z;
        this.f5363c++;
        this.modCount++;
    }

    private final void b(int i) {
        if (i < 0 || i >= this.f5363c) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    private final String c(int i) {
        int i2 = this.f5363c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq<Boolean> a(int i) {
        if (i >= this.f5363c) {
            return new aa(Arrays.copyOf(this.f5362b, i), this.f5363c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(boolean z) {
        a(this.f5363c, z);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a(i, ((Boolean) obj).booleanValue());
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Boolean> collection) {
        c();
        bl.a(collection);
        if (!(collection instanceof aa)) {
            return super.addAll(collection);
        }
        aa aaVar = (aa) collection;
        int i = aaVar.f5363c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5363c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        boolean[] zArr = this.f5362b;
        if (i3 > zArr.length) {
            this.f5362b = Arrays.copyOf(zArr, i3);
        }
        System.arraycopy(aaVar.f5362b, 0, this.f5362b, this.f5363c, aaVar.f5363c);
        this.f5363c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aa)) {
            return super.equals(obj);
        }
        aa aaVar = (aa) obj;
        if (this.f5363c != aaVar.f5363c) {
            return false;
        }
        boolean[] zArr = aaVar.f5362b;
        for (int i = 0; i < this.f5363c; i++) {
            if (this.f5362b[i] != zArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        b(i);
        return Boolean.valueOf(this.f5362b[i]);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iA = 1;
        for (int i = 0; i < this.f5363c; i++) {
            iA = (iA * 31) + bl.a(this.f5362b[i]);
        }
        return iA;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        b(i);
        boolean[] zArr = this.f5362b;
        boolean z = zArr[i];
        int i2 = this.f5363c;
        if (i < i2 - 1) {
            System.arraycopy(zArr, i + 1, zArr, i, i2 - i);
        }
        this.f5363c--;
        this.modCount++;
        return Boolean.valueOf(z);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        for (int i = 0; i < this.f5363c; i++) {
            if (obj.equals(Boolean.valueOf(this.f5362b[i]))) {
                boolean[] zArr = this.f5362b;
                System.arraycopy(zArr, i + 1, zArr, i, this.f5363c - i);
                this.f5363c--;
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
        boolean[] zArr = this.f5362b;
        System.arraycopy(zArr, i2, zArr, i, this.f5363c - i2);
        this.f5363c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c();
        b(i);
        boolean[] zArr = this.f5362b;
        boolean z = zArr[i];
        zArr[i] = zBooleanValue;
        return Boolean.valueOf(z);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5363c;
    }
}
