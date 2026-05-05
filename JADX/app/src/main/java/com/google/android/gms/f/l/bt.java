package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
final class bt<E> extends be<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final be<Object> f6409a = new bt(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f6410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f6411c;

    bt(Object[] objArr, int i) {
        this.f6410b = objArr;
        this.f6411c = i;
    }

    @Override // com.google.android.gms.f.l.be, com.google.android.gms.f.l.ay
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6410b, 0, objArr, i, this.f6411c);
        return i + this.f6411c;
    }

    @Override // com.google.android.gms.f.l.ay
    final Object[] b() {
        return this.f6410b;
    }

    @Override // com.google.android.gms.f.l.ay
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.l.ay
    final int d() {
        return this.f6411c;
    }

    @Override // java.util.List
    public final E get(int i) {
        r.a(i, this.f6411c, "index");
        return (E) this.f6410b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6411c;
    }
}
