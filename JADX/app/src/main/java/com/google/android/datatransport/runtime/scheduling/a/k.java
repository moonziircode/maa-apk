package com.google.android.datatransport.runtime.scheduling.a;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.google.android.datatransport.runtime.a.a.b<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4800b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<d> f4801c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<l> f4802d;

    public k(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<d> aVar3, javax.a.a<l> aVar4) {
        this.f4799a = aVar;
        this.f4800b = aVar2;
        this.f4801c = aVar3;
        this.f4802d = aVar4;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j d() {
        return a(this.f4799a.d(), this.f4800b.d(), this.f4801c.d(), this.f4802d.d());
    }

    public static k a(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<d> aVar3, javax.a.a<l> aVar4) {
        return new k(aVar, aVar2, aVar3, aVar4);
    }

    public static j a(com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, Object obj, Object obj2) {
        return new j(aVar, aVar2, (d) obj, (l) obj2);
    }
}
