package com.google.android.gms.f.k;

/* JADX INFO: loaded from: classes.dex */
final class g<E> extends c<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<E> f6337a;

    g(i<E> iVar, int i) {
        super(iVar.size(), i);
        this.f6337a = iVar;
    }

    @Override // com.google.android.gms.f.k.c
    protected final E a(int i) {
        return this.f6337a.get(i);
    }
}
