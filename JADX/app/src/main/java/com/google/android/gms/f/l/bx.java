package com.google.android.gms.f.l;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class bx<E> extends bf<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final transient E f6416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f6417b;

    bx(E e) {
        Objects.requireNonNull(e);
        this.f6416a = e;
    }

    @Override // com.google.android.gms.f.l.ay
    final int a(Object[] objArr, int i) {
        objArr[i] = this.f6416a;
        return i + 1;
    }

    @Override // com.google.android.gms.f.l.bf, com.google.android.gms.f.l.ay
    /* JADX INFO: renamed from: a */
    public final bz<E> iterator() {
        return new bg(this.f6416a);
    }

    @Override // com.google.android.gms.f.l.ay, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f6416a.equals(obj);
    }

    @Override // com.google.android.gms.f.l.bf
    final boolean e() {
        return this.f6417b != 0;
    }

    @Override // com.google.android.gms.f.l.bf
    final be<E> g() {
        return be.a(this.f6416a);
    }

    @Override // com.google.android.gms.f.l.bf, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.f6417b;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.f6416a.hashCode();
        this.f6417b = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.f.l.bf, com.google.android.gms.f.l.ay, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new bg(this.f6416a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.f6416a.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    bx(E e, int i) {
        this.f6416a = e;
        this.f6417b = i;
    }
}
