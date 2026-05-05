package com.google.android.gms.f.k;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class n<E> extends j<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final n<Object> f6348a = new n<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f6349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f6350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f6351d;
    private final transient int e;
    private final transient int f;

    n(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f6349b = objArr;
        this.f6350c = objArr2;
        this.f6351d = i2;
        this.e = i;
        this.f = i3;
    }

    @Override // com.google.android.gms.f.k.f
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6349b, 0, objArr, 0, this.f);
        return this.f;
    }

    @Override // com.google.android.gms.f.k.j, com.google.android.gms.f.k.f
    /* JADX INFO: renamed from: a */
    public final p<E> iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.f.k.f
    final Object[] b() {
        return this.f6349b;
    }

    @Override // com.google.android.gms.f.k.f
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.k.f, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f6350c;
        if (obj == null || objArr == null) {
            return false;
        }
        int iA = e.a(obj.hashCode());
        while (true) {
            int i = iA & this.f6351d;
            Object obj2 = objArr[i];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iA = i + 1;
        }
    }

    @Override // com.google.android.gms.f.k.f
    final int d() {
        return this.f;
    }

    @Override // com.google.android.gms.f.k.j
    final boolean e() {
        return true;
    }

    @Override // com.google.android.gms.f.k.j
    final i<E> g() {
        return i.b(this.f6349b, this.f);
    }

    @Override // com.google.android.gms.f.k.j, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // com.google.android.gms.f.k.j, com.google.android.gms.f.k.f, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
