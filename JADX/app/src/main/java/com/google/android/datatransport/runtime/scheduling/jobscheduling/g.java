package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.google.android.datatransport.runtime.a.a.b<f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Context> f4844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.backends.e> f4845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> f4846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<j> f4847d;
    private final javax.a.a<Executor> e;
    private final javax.a.a<com.google.android.datatransport.runtime.d.b> f;
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> g;

    public g(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar3, javax.a.a<j> aVar4, javax.a.a<Executor> aVar5, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar6, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar7) {
        this.f4844a = aVar;
        this.f4845b = aVar2;
        this.f4846c = aVar3;
        this.f4847d = aVar4;
        this.e = aVar5;
        this.f = aVar6;
        this.g = aVar7;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public f d() {
        return a(this.f4844a.d(), this.f4845b.d(), this.f4846c.d(), this.f4847d.d(), this.e.d(), this.f.d(), this.g.d());
    }

    public static g a(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.backends.e> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar3, javax.a.a<j> aVar4, javax.a.a<Executor> aVar5, javax.a.a<com.google.android.datatransport.runtime.d.b> aVar6, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar7) {
        return new g(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    public static f a(Context context, com.google.android.datatransport.runtime.backends.e eVar, com.google.android.datatransport.runtime.scheduling.a.c cVar, j jVar, Executor executor, com.google.android.datatransport.runtime.d.b bVar, com.google.android.datatransport.runtime.e.a aVar) {
        return new f(context, eVar, cVar, jVar, executor, bVar, aVar);
    }
}
