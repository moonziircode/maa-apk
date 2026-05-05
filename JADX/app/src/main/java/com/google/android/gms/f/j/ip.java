package com.google.android.gms.f.j;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ip extends he<Float> implements je, km, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ip f6051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f6052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6053c;

    static {
        ip ipVar = new ip(new float[0], 0);
        f6051a = ipVar;
        ipVar.b();
    }

    ip() {
        this(new float[10], 0);
    }

    private final String b(int i) {
        int i2 = this.f6053c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void c(int i) {
        if (i < 0 || i >= this.f6053c) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    @Override // com.google.android.gms.f.j.je
    public final /* synthetic */ je a(int i) {
        if (i >= this.f6053c) {
            return new ip(Arrays.copyOf(this.f6052b, i), this.f6053c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(float f) {
        a();
        int i = this.f6053c;
        float[] fArr = this.f6052b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f6052b = fArr2;
        }
        float[] fArr3 = this.f6052b;
        int i2 = this.f6053c;
        this.f6053c = i2 + 1;
        fArr3[i2] = f;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        int i2;
        float fFloatValue = ((Float) obj).floatValue();
        a();
        if (i < 0 || i > (i2 = this.f6053c)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        float[] fArr = this.f6052b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f6052b, i, fArr2, i + 1, this.f6053c - i);
            this.f6052b = fArr2;
        }
        this.f6052b[i] = fFloatValue;
        this.f6053c++;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        a();
        jf.a(collection);
        if (!(collection instanceof ip)) {
            return super.addAll(collection);
        }
        ip ipVar = (ip) collection;
        int i = ipVar.f6053c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f6053c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f6052b;
        if (i3 > fArr.length) {
            this.f6052b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(ipVar.f6052b, 0, this.f6052b, this.f6053c, ipVar.f6053c);
        this.f6053c = i3;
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
        if (!(obj instanceof ip)) {
            return super.equals(obj);
        }
        ip ipVar = (ip) obj;
        if (this.f6053c != ipVar.f6053c) {
            return false;
        }
        float[] fArr = ipVar.f6052b;
        for (int i = 0; i < this.f6053c; i++) {
            if (Float.floatToIntBits(this.f6052b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        c(i);
        return Float.valueOf(this.f6052b[i]);
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f6053c; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f6052b[i]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int i = this.f6053c;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f6052b[i2] == fFloatValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        a();
        c(i);
        float[] fArr = this.f6052b;
        float f = fArr[i];
        if (i < this.f6053c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.f6053c--;
        this.modCount++;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f6052b;
        System.arraycopy(fArr, i2, fArr, i, this.f6053c - i2);
        this.f6053c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        a();
        c(i);
        float[] fArr = this.f6052b;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6053c;
    }

    private ip(float[] fArr, int i) {
        this.f6052b = fArr;
        this.f6053c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* synthetic */ boolean add(Object obj) {
        a(((Float) obj).floatValue());
        return true;
    }
}
