package com.google.android.gms.f.l;

import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class bu<E> extends bf<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final bu<Object> f6412a = new bu<>(new Object[0], 0, null, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f6413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Object[] f6414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient int f6415d;
    private final transient int e;
    private final transient int f;

    bu(Object[] objArr, int i, Object[] objArr2, int i2, int i3) {
        this.f6413b = objArr;
        this.f6414c = objArr2;
        this.f6415d = i2;
        this.e = i;
        this.f = i3;
    }

    @Override // com.google.android.gms.f.l.ay
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6413b, 0, objArr, i, this.f);
        return i + this.f;
    }

    @Override // com.google.android.gms.f.l.bf, com.google.android.gms.f.l.ay
    /* JADX INFO: renamed from: a */
    public final bz<E> iterator() {
        return f().listIterator(0);
    }

    @Override // com.google.android.gms.f.l.ay
    final Object[] b() {
        return this.f6413b;
    }

    @Override // com.google.android.gms.f.l.ay
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.l.ay, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(@NullableDecl Object obj) {
        Object[] objArr = this.f6414c;
        if (obj == null || objArr == null) {
            return false;
        }
        int iA = av.a(obj);
        while (true) {
            int i = iA & this.f6415d;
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

    @Override // com.google.android.gms.f.l.ay
    final int d() {
        return this.f;
    }

    @Override // com.google.android.gms.f.l.bf
    final boolean e() {
        return true;
    }

    @Override // com.google.android.gms.f.l.bf
    final be<E> g() {
        return be.b(this.f6413b, this.f);
    }

    @Override // com.google.android.gms.f.l.bf, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.e;
    }

    @Override // com.google.android.gms.f.l.bf, com.google.android.gms.f.l.ay, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }
}
