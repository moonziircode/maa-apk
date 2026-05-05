package com.google.firebase.perf.b.b;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements a.b.b<com.google.firebase.e.b<com.google.android.datatransport.g>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f10369a;

    public h(a aVar) {
        this.f10369a = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public com.google.firebase.e.b<com.google.android.datatransport.g> d() {
        return b(this.f10369a);
    }

    public static h a(a aVar) {
        return new h(aVar);
    }

    public static com.google.firebase.e.b<com.google.android.datatransport.g> b(a aVar) {
        return (com.google.firebase.e.b) a.b.d.a(aVar.d(), "Cannot return null from a non-@Nullable @Provides method");
    }
}
