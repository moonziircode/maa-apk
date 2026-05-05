package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
final class hu<E> extends hq<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final hq<Object> f7351a = new hu(new Object[0], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final transient Object[] f7352b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient int f7353c;

    hu(Object[] objArr, int i) {
        this.f7352b = objArr;
        this.f7353c = i;
    }

    @Override // com.google.android.gms.f.m.hq, com.google.android.gms.f.m.hm
    final int a(Object[] objArr, int i) {
        System.arraycopy(this.f7352b, 0, objArr, 0, this.f7353c);
        return this.f7353c;
    }

    @Override // com.google.android.gms.f.m.hm
    final Object[] b() {
        return this.f7352b;
    }

    @Override // com.google.android.gms.f.m.hm
    final int c() {
        return 0;
    }

    @Override // com.google.android.gms.f.m.hm
    final int d() {
        return this.f7353c;
    }

    @Override // java.util.List
    public final E get(int i) {
        ef.a(i, this.f7353c, "index");
        return (E) this.f7352b[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f7353c;
    }
}
