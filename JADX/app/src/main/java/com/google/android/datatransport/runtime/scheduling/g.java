package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.j;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.google.android.datatransport.runtime.a.a.b<j> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final javax.a.a<Context> f4815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> f4816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.e> f4817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final javax.a.a<com.google.android.datatransport.runtime.e.a> f4818d;

    public g(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.e> aVar3, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar4) {
        this.f4815a = aVar;
        this.f4816b = aVar2;
        this.f4817c = aVar3;
        this.f4818d = aVar4;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public j d() {
        return a(this.f4815a.d(), this.f4816b.d(), this.f4817c.d(), this.f4818d.d());
    }

    public static g a(javax.a.a<Context> aVar, javax.a.a<com.google.android.datatransport.runtime.scheduling.a.c> aVar2, javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.e> aVar3, javax.a.a<com.google.android.datatransport.runtime.e.a> aVar4) {
        return new g(aVar, aVar2, aVar3, aVar4);
    }

    public static j a(Context context, com.google.android.datatransport.runtime.scheduling.a.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.e eVar, com.google.android.datatransport.runtime.e.a aVar) {
        return (j) com.google.android.datatransport.runtime.a.a.e.a(f.a(context, cVar, eVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }
}
