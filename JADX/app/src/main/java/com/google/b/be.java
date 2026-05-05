package com.google.b;

import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class be<E> extends c<E> implements RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final be<Object> f8975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f8976b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8977c;

    static {
        be<Object> beVar = new be<>(new Object[0], 0);
        f8975a = beVar;
        beVar.b();
    }

    public static <E> be<E> d() {
        return (be<E>) f8975a;
    }

    be() {
        this(new Object[10], 0);
    }

    private be(E[] eArr, int i) {
        this.f8976b = eArr;
        this.f8977c = i;
    }

    @Override // com.google.b.aa.j
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public be<E> e(int i) {
        if (i < this.f8977c) {
            throw new IllegalArgumentException();
        }
        return new be<>(Arrays.copyOf(this.f8976b, i), this.f8977c);
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e) {
        c();
        int i = this.f8977c;
        E[] eArr = this.f8976b;
        if (i == eArr.length) {
            this.f8976b = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f8976b;
        int i2 = this.f8977c;
        this.f8977c = i2 + 1;
        eArr2[i2] = e;
        this.modCount++;
        return true;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    public void add(int i, E e) {
        int i2;
        c();
        if (i < 0 || i > (i2 = this.f8977c)) {
            throw new IndexOutOfBoundsException(d(i));
        }
        E[] eArr = this.f8976b;
        if (i2 < eArr.length) {
            System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
        } else {
            E[] eArr2 = (E[]) b(((i2 * 3) / 2) + 1);
            System.arraycopy(this.f8976b, 0, eArr2, 0, i);
            System.arraycopy(this.f8976b, i, eArr2, i + 1, this.f8977c - i);
            this.f8976b = eArr2;
        }
        this.f8976b[i] = e;
        this.f8977c++;
        this.modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        c(i);
        return this.f8976b[i];
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    public E remove(int i) {
        c();
        c(i);
        E[] eArr = this.f8976b;
        E e = eArr[i];
        if (i < this.f8977c - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (r2 - i) - 1);
        }
        this.f8977c--;
        this.modCount++;
        return e;
    }

    @Override // com.google.b.c, java.util.AbstractList, java.util.List
    public E set(int i, E e) {
        c();
        c(i);
        E[] eArr = this.f8976b;
        E e2 = eArr[i];
        eArr[i] = e;
        this.modCount++;
        return e2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f8977c;
    }

    private static <E> E[] b(int i) {
        return (E[]) new Object[i];
    }

    private void c(int i) {
        if (i < 0 || i >= this.f8977c) {
            throw new IndexOutOfBoundsException(d(i));
        }
    }

    private String d(int i) {
        return "Index:" + i + ", Size:" + this.f8977c;
    }
}
