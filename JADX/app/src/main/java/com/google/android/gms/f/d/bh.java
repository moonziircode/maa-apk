package com.google.android.gms.f.d;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class bh extends w<Float> implements bq<Float>, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final bh f5429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float[] f5430b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f5431c;

    static {
        bh bhVar = new bh();
        f5429a = bhVar;
        bhVar.b();
    }

    bh() {
        this(new float[10], 0);
    }

    private bh(float[] fArr, int i) {
        this.f5430b = fArr;
        this.f5431c = i;
    }

    private final void a(int i, float f) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f5431c)) {
            throw new IndexOutOfBoundsException(c(i));
        }
        float[] fArr = this.f5430b;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[((i2 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.f5430b, i, fArr2, i + 1, this.f5431c - i);
            this.f5430b = fArr2;
        }
        this.f5430b[i] = f;
        this.f5431c++;
        this.modCount++;
    }

    private final void b(int i) {
        if (i < 0 || i >= this.f5431c) {
            throw new IndexOutOfBoundsException(c(i));
        }
    }

    private final String c(int i) {
        int i2 = this.f5431c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.f.d.bq
    public final /* synthetic */ bq<Float> a(int i) {
        if (i >= this.f5431c) {
            return new bh(Arrays.copyOf(this.f5430b, i), this.f5431c);
        }
        throw new IllegalArgumentException();
    }

    public final void a(float f) {
        a(this.f5431c, f);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        a(i, ((Float) obj).floatValue());
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends Float> collection) {
        c();
        bl.a(collection);
        if (!(collection instanceof bh)) {
            return super.addAll(collection);
        }
        bh bhVar = (bh) collection;
        int i = bhVar.f5431c;
        if (i == 0) {
            return false;
        }
        int i2 = this.f5431c;
        if (Reader.READ_DONE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        float[] fArr = this.f5430b;
        if (i3 > fArr.length) {
            this.f5430b = Arrays.copyOf(fArr, i3);
        }
        System.arraycopy(bhVar.f5430b, 0, this.f5430b, this.f5431c, bhVar.f5431c);
        this.f5431c = i3;
        this.modCount++;
        return true;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bh)) {
            return super.equals(obj);
        }
        bh bhVar = (bh) obj;
        if (this.f5431c != bhVar.f5431c) {
            return false;
        }
        float[] fArr = bhVar.f5430b;
        for (int i = 0; i < this.f5431c; i++) {
            if (this.f5430b[i] != fArr[i]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        b(i);
        return Float.valueOf(this.f5430b[i]);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iFloatToIntBits = 1;
        for (int i = 0; i < this.f5431c; i++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f5430b[i]);
        }
        return iFloatToIntBits;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        c();
        b(i);
        float[] fArr = this.f5430b;
        float f = fArr[i];
        int i2 = this.f5431c;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, i2 - i);
        }
        this.f5431c--;
        this.modCount++;
        return Float.valueOf(f);
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        c();
        for (int i = 0; i < this.f5431c; i++) {
            if (obj.equals(Float.valueOf(this.f5430b[i]))) {
                float[] fArr = this.f5430b;
                System.arraycopy(fArr, i + 1, fArr, i, this.f5431c - i);
                this.f5431c--;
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
        float[] fArr = this.f5430b;
        System.arraycopy(fArr, i2, fArr, i, this.f5431c - i2);
        this.f5431c -= i2 - i;
        this.modCount++;
    }

    @Override // com.google.android.gms.f.d.w, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        float fFloatValue = ((Float) obj).floatValue();
        c();
        b(i);
        float[] fArr = this.f5430b;
        float f = fArr[i];
        fArr[i] = fFloatValue;
        return Float.valueOf(f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f5431c;
    }
}
