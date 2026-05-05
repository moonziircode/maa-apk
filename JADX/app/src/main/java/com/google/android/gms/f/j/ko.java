package com.google.android.gms.f.j;

import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class ko<E> extends he<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ko<Object> f6107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f6108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6109c;

    static {
        ko<Object> koVar = new ko<>(new Object[0], 0);
        f6107a = koVar;
        koVar.b();
    }

    ko() {
        this(new Object[10], 0);
    }

    private final String b(int i) {
        int i2 = this.f6109c;
        StringBuilder sb = new StringBuilder(35);
        sb.append("Index:");
        sb.append(i);
        sb.append(", Size:");
        sb.append(i2);
        return sb.toString();
    }

    private final void c(int i) {
        if (i < 0 || i >= this.f6109c) {
            throw new IndexOutOfBoundsException(b(i));
        }
    }

    public static <E> ko<E> d() {
        return (ko<E>) f6107a;
    }

    @Override // com.google.android.gms.f.j.je
    public final /* synthetic */ je a(int i) {
        if (i >= this.f6109c) {
            return new ko(Arrays.copyOf(this.f6108b, i), this.f6109c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final void add(int i, E e) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.f6109c)) {
            throw new IndexOutOfBoundsException(b(i));
        }
        E[] eArr = this.f6108b;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) new Object[((i2 * 3) / 2) + 1];
            System.arraycopy(eArr, 0, eArr2, 0, i);
            System.arraycopy(this.f6108b, i, eArr2, i + 1, this.f6109c - i);
            this.f6108b = eArr2;
        }
        this.f6108b[i] = e;
        this.f6109c++;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int i) {
        c(i);
        return this.f6108b[i];
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final E remove(int i) {
        a();
        c(i);
        E[] eArr = this.f6108b;
        E e = eArr[i];
        if (i < this.f6109c - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (r2 - i) - 1);
        }
        this.f6109c--;
        this.modCount++;
        return e;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.List
    public final E set(int i, E e) {
        a();
        c(i);
        E[] eArr = this.f6108b;
        E e2 = eArr[i];
        eArr[i] = e;
        this.modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6109c;
    }

    private ko(E[] eArr, int i) {
        this.f6108b = eArr;
        this.f6109c = i;
    }

    @Override // com.google.android.gms.f.j.he, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E e) {
        a();
        int i = this.f6109c;
        E[] eArr = this.f6108b;
        if (i == eArr.length) {
            this.f6108b = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f6108b;
        int i2 = this.f6109c;
        this.f6109c = i2 + 1;
        eArr2[i2] = e;
        this.modCount++;
        return true;
    }
}
