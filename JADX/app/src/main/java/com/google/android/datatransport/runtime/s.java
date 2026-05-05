package com.google.android.datatransport.runtime;

/* JADX INFO: loaded from: classes.dex */
public final class s implements com.google.android.datatransport.runtime.a.a.b<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4771a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.c> f4773c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.f> f4774d;
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.h> e;

    public s(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.c> aVar3, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.f> aVar4, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.h> aVar5) {
        this.f4771a = aVar;
        this.f4772b = aVar2;
        this.f4773c = aVar3;
        this.f4774d = aVar4;
        this.e = aVar5;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public q d() {
        return a(this.f4771a.d(), this.f4772b.d(), this.f4773c.d(), this.f4774d.d(), this.e.d());
    }

    public static s a(javax.a.a<com.google.android.datatransport.runtime.e.a> aVar, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.c> aVar3, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.f> aVar4, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.h> aVar5) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static q a(com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, com.google.android.datatransport.runtime.scheduling.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.f fVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.h hVar) {
        return new q(aVar, aVar2, cVar, fVar, hVar);
    }
}
