package com.google.firebase.perf.b.b;

import com.google.firebase.remoteconfig.i;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements a.b.b<com.google.firebase.e.b<i>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10367a;

    public f(a aVar) {
        this.f10367a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.e.b<i> d() {
        return b(this.f10367a);
    }

    public static f a(a aVar) {
        return new f(aVar);
    }

    public static com.google.firebase.e.b<i> b(a aVar) {
        return (com.google.firebase.e.b) a.b.d.a(aVar.c(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
