package com.google.firebase.perf.b.b;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements a.b.b<com.google.firebase.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10364a;

    public c(a aVar) {
        this.f10364a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.b d() {
        return b(this.f10364a);
    }

    public static c a(a aVar) {
        return new c(aVar);
    }

    public static com.google.firebase.b b(a aVar) {
        return (com.google.firebase.b) a.b.d.a(aVar.a(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
