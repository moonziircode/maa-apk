package com.google.b;

import com.google.b.aa;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class w extends c<Float> implements aa.f, bb, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f9117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f9118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9119c;

    static {
        w wVar = new w(new float[0], 0);
        f9117a = wVar;
        wVar.b();
    }

    w() {
        this(new float[10], 0);
    }

    private w(float[] fArr, int i) {
        this.f9118b = fArr;
        this.f9119c = i;
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        c();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f9118b;
        System.arraycopy(fArr, i2, fArr, i, this.f9119c - i2);
        this.f9119c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return super.equals(obj);
        }
        w wVar = (w) obj;
        if (this.f9119c != wVar.f9119c) {
            return false;
        }
        float[] fArr = wVar.f9118b;
        for (int i = 0; i < this.f9119c; i++) {
            if (Float.floatToIntBits(this.f9118b[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f9119c; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f9118b[i]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public aa.f e(int i) {
        if (i < this.f9119c) {
            throw new IllegalArgumentException();
        }
        return new w(Arrays.copyOf(this.f9118b, i), this.f9119c);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Float get(int i) {
        return Float.valueOf(c(i));
    }

    public float c(int i) {
        f(i);
        return this.f9118b[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f9118b[i] == fFloatValue) {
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
        return this.f9119c;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Float set(int i, Float f) {
        return Float.valueOf(a(i, f.floatValue()));
    }

    public float a(int i, float f) {
        c();
        f(i);
        float[] fArr = this.f9118b;
        float f2 = fArr[i];
        fArr[i] = f;
        return f2;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f) {
        a(f.floatValue());
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Float f) {
        b(i, f.floatValue());
    }

    public void a(float f) {
        c();
        int i = this.f9119c;
        float[] fArr = this.f9118b;
        if (i == fArr.length) {
            float[] fArr2 = new float[((i * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.f9118b = fArr2;
        }
        float[] fArr3 = this.f9118b;
        int i2 = this.f9119c;
        this.f9119c = i2 + 1;
        fArr3[i2] = f;
    }

    private void b(int i, float f) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f9119c)) {
            throw new IndexOutOfBoundsException(g(i));
        }
        float[] fArr = this.f9118b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f9118b, i, fArr2, i + 1, this.f9119c - i);
            this.f9118b = fArr2;
        }
        this.f9118b[i] = f;
        this.f9119c++;
        this.modCount++;
    }

    @Override // com.google.b.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        c();
        aa.a(collection);
        if (!(collection instanceof w)) {
            return super.addAll(collection);
        }
        w wVar = (w) collection;
        int i = wVar.f9119c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f9119c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f9118b;
        if (i3 > fArr.length) {
            this.f9118b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(wVar.f9118b, 0, this.f9118b, this.f9119c, wVar.f9119c);
        this.f9119c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Float remove(int i) {
        c();
        f(i);
        float[] fArr = this.f9118b;
        float f = fArr[i];
        if (i < this.f9119c - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (r2 - i) - 1);
        }
        this.f9119c--;
        this.modCount++;
        return Float.valueOf(f);
    }

    private void f(int i) {
        if (i < 0 || i >= this.f9119c) {
            throw new IndexOutOfBoundsException(g(i));
        }
    }

    private String g(int i) {
        return "Index:" + i + ", Size:" + this.f9119c;
    }
}
