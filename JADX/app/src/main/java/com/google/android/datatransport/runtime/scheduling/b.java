package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.j;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.android.datatransport.runtime.a.a.b<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Executor> f4810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.backends.e> f4811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<j> f4812c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> f4813d;
    private final javax.a.a<com.google.android.datatransport.runtime.d.b> e;

    public b(javax.a.a<Executor> aVar, javax.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, javax.a.a<j> aVar3, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar4, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar5) {
        this.f4810a = aVar;
        this.f4811b = aVar2;
        this.f4812c = aVar3;
        this.f4813d = aVar4;
        this.e = aVar5;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a d() {
        return a(this.f4810a.d(), this.f4811b.d(), this.f4812c.d(), this.f4813d.d(), this.e.d());
    }

    public static b a(javax.a.a<Executor> aVar, javax.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, javax.a.a<j> aVar3, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar4, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar5) {
        return new b(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static a a(Executor executor, com.google.android.datatransport.runtime.backends.e eVar, j jVar, com.google.android.datatransport.runtime.scheduling.a.c cVar, com.google.android.datatransport.runtime.d.b bVar) {
        return new a(executor, eVar, jVar, cVar, bVar);
    }
}
