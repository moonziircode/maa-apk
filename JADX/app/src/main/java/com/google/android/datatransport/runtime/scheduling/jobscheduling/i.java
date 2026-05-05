package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class i implements com.google.android.datatransport.runtime.a.a.b<h> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Executor> f4852a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> f4853b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<j> f4854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.d.b> f4855d;

    public i(javax.a.a<Executor> aVar, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar2, javax.a.a<j> aVar3, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar4) {
        this.f4852a = aVar;
        this.f4853b = aVar2;
        this.f4854c = aVar3;
        this.f4855d = aVar4;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h d() {
        return a(this.f4852a.d(), this.f4853b.d(), this.f4854c.d(), this.f4855d.d());
    }

    public static i a(javax.a.a<Executor> aVar, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar2, javax.a.a<j> aVar3, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static h a(Executor executor, com.google.android.datatransport.runtime.scheduling.a.c cVar, j jVar, com.google.android.datatransport.runtime.d.b bVar) {
        return new h(executor, cVar, jVar, bVar);
    }
}
