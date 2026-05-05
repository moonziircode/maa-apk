package com.google.firebase.perf.b.b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements a.b.b<com.google.firebase.perf.config.a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10363a;

    public b(a aVar) {
        this.f10363a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.perf.config.a d() {
        return b(this.f10363a);
    }

    public static b a(a aVar) {
        return new b(aVar);
    }

    public static com.google.firebase.perf.config.a b(a aVar) {
        return (com.google.firebase.perf.config.a) a.b.d.a(aVar.f(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
