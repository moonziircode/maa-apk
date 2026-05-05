package com.google.android.datatransport.runtime;

import android.content.Context;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class q implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile r f4767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4768b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.e.a f4769c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.c f4770d;
    private final com.google.android.datatransport.runtime.scheduling.jobscheduling.f e;

    q(com.google.android.datatransport.runtime.e.a aVar, com.google.android.datatransport.runtime.e.a aVar2, com.google.android.datatransport.runtime.scheduling.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.f fVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.h hVar) {
        this.f4768b = aVar;
        this.f4769c = aVar2;
        this.f4770d = cVar;
        this.e = fVar;
        hVar.a();
    }

    public static void a(Context context) {
        if (f4767a == null) {
            synchronized (q.class) {
                if (f4767a == null) {
                    f4767a = d.a().b(context).a();
                }
            }
        }
    }

    public static q a() {
        r rVar = f4767a;
        if (rVar == null) {
            throw new IllegalStateException("Not initialized!");
        }
        return rVar.b();
    }

    public com.google.android.datatransport.g a(e eVar) {
        return new n(b(eVar), m.d().a(eVar.a()).a(eVar.b()).a(), this);
    }

    private static Set<com.google.android.datatransport.b> b(e eVar) {
        if (eVar instanceof f) {
            return Collections.unmodifiableSet(((f) eVar).c());
        }
        return Collections.singleton(com.google.android.datatransport.b.a("proto"));
    }

    public com.google.android.datatransport.runtime.scheduling.jobscheduling.f b() {
        return this.e;
    }

    @Override // com.google.android.datatransport.runtime.p
    public void a(l lVar, com.google.android.datatransport.h hVar) {
        this.f4770d.a(lVar.a().a(lVar.c().c()), a(lVar), hVar);
    }

    private h a(l lVar) {
        return h.i().a(this.f4768b.a()).b(this.f4769c.a()).a(lVar.b()).a(new g(lVar.e(), lVar.f())).a(lVar.c().a()).b();
    }
}
