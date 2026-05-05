package com.google.android.gms.f.m;

/* JADX INFO: loaded from: classes.dex */
final class ho<E> extends gh<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final hq<E> f7343a;

    ho(hq<E> hqVar, int i) {
        super(hqVar.size(), i);
        this.f7343a = hqVar;
    }

    @Override // com.google.android.gms.f.m.gh
    protected final E a(int i) {
        return this.f7343a.get(i);
    }
}
