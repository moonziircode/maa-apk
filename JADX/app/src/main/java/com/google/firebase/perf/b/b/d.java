package com.google.firebase.perf.b.b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements a.b.b<com.google.firebase.installations.d> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10365a;

    public d(a aVar) {
        this.f10365a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.installations.d d() {
        return b(this.f10365a);
    }

    public static d a(a aVar) {
        return new d(aVar);
    }

    public static com.google.firebase.installations.d b(a aVar) {
        return (com.google.firebase.installations.d) a.b.d.a(aVar.b(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
