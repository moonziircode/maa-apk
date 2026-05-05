package com.google.android.gms.f.l;

/* JADX INFO: loaded from: classes.dex */
final class bb<E> extends t<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final be<E> f6395a;

    bb(be<E> beVar, int i) {
        super(beVar.size(), i);
        this.f6395a = beVar;
    }

    @Override // com.google.android.gms.f.l.t
    protected final E a(int i) {
        return this.f6395a.get(i);
    }
}
