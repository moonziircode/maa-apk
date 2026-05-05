package com.google.android.gms.f.k;

/* JADX INFO: loaded from: classes.dex */
final class m<E> extends i<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i<Object> f6345a = new m(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f6346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f6347c;

    m(Object[] objArr, int i) {
        this.f6346b = objArr;
        this.f6347c = i;
    }

    @Override // com.google.android.gms.f.k.i, com.google.android.gms.f.k.f
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f6346b, 0, objArr, 0, this.f6347c);
        return this.f6347c;
    }

    @Override // com.google.android.gms.f.k.f
    final Object[] b() {
        return this.f6346b;
    }

    @Override // com.google.android.gms.f.k.f
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.k.f
    final int d() {
        return this.f6347c;
    }

    @Override // java.util.List
    public final E get(int i) {
        ay.a(i, this.f6347c, "index");
        return (E) this.f6346b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f6347c;
    }
}
