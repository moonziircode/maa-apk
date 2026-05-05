package com.google.android.gms.f.m;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class hv<E> extends hr<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final hv<Object> f7354a = new hv<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f7355b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f7356c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f7357d;
    private final transient int e;
    private final transient int f;

    hv(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f7355b = objArr;
        this.f7356c = objArr2;
        this.f7357d = i2;
        this.e = i;
        this.f = i3;
    }

    @Override // com.google.android.gms.f.m.hm
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f7355b, 0, objArr, 0, this.f);
        return this.f;
    }

    @Override // com.google.android.gms.f.m.hr, com.google.android.gms.f.m.hm
    /* JADX INFO: renamed from: a */
    public final hx<E> iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.f.m.hm
    final Object[] b() {
        return this.f7355b;
    }

    @Override // com.google.android.gms.f.m.hm
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.m.hm, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f7356c;
        if (obj == null || objArr == null) {
            return false;
        }
        int iA = hi.a(obj.hashCode());
        while (true) {
            int i = iA & this.f7357d;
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

    @Override // com.google.android.gms.f.m.hm
    final int d() {
        return this.f;
    }

    @Override // com.google.android.gms.f.m.hr
    final boolean e() {
        return true;
    }

    @Override // com.google.android.gms.f.m.hr
    final hq<E> g() {
        return hq.b(this.f7355b, this.f);
    }

    @Override // com.google.android.gms.f.m.hr, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // com.google.android.gms.f.m.hr, com.google.android.gms.f.m.hm, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
