package com.google.android.datatransport.runtime;

import android.content.Context;
import com.google.android.datatransport.runtime.r;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class d extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private javax.a.a<Executor> f4746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private javax.a.a<Context> f4747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private javax.a.a f4748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private javax.a.a f4749d;
    private javax.a.a e;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.a.j> f;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.e> g;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.j> h;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.a> i;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.f> j;
    private javax.a.a<com.google.android.datatransport.runtime.scheduling.jobscheduling.h> k;
    private javax.a.a<q> l;

    private d(Context context) {
        a(context);
    }

    public static r.a a() {
        return new a();
    }

    private void a(Context context) {
        this.f4746a = com.google.android.datatransport.runtime.a.a.a.a(j.b());
        com.google.android.datatransport.runtime.a.a.b bVarA = com.google.android.datatransport.runtime.a.a.c.a(context);
        this.f4747b = bVarA;
        com.google.android.datatransport.runtime.backends.j jVarA = com.google.android.datatransport.runtime.backends.j.a(bVarA, com.google.android.datatransport.runtime.e.c.b(), com.google.android.datatransport.runtime.e.d.b());
        this.f4748c = jVarA;
        this.f4749d = com.google.android.datatransport.runtime.a.a.a.a(com.google.android.datatransport.runtime.backends.l.a(this.f4747b, jVarA));
        this.e = com.google.android.datatransport.runtime.scheduling.a.m.a(this.f4747b, com.google.android.datatransport.runtime.scheduling.a.f.b(), com.google.android.datatransport.runtime.scheduling.a.g.b());
        this.f = com.google.android.datatransport.runtime.a.a.a.a(com.google.android.datatransport.runtime.scheduling.a.k.a(com.google.android.datatransport.runtime.e.c.b(), com.google.android.datatransport.runtime.e.d.b(), com.google.android.datatransport.runtime.scheduling.a.h.b(), (javax.a.a<com.google.android.datatransport.runtime.scheduling.a.l>) this.e));
        com.google.android.datatransport.runtime.scheduling.e eVarA = com.google.android.datatransport.runtime.scheduling.e.a(com.google.android.datatransport.runtime.e.c.b());
        this.g = eVarA;
        com.google.android.datatransport.runtime.scheduling.g gVarA = com.google.android.datatransport.runtime.scheduling.g.a(this.f4747b, this.f, eVarA, com.google.android.datatransport.runtime.e.d.b());
        this.h = gVarA;
        javax.a.a<Executor> aVar = this.f4746a;
        javax.a.a aVar2 = this.f4749d;
        javax.a.a<com.google.android.datatransport.runtime.scheduling.a.j> aVar3 = this.f;
        this.i = com.google.android.datatransport.runtime.scheduling.b.a(aVar, (javax.a.a<com.google.android.datatransport.runtime.backends.e>) aVar2, gVarA, aVar3, aVar3);
        javax.a.a<Context> aVar4 = this.f4747b;
        javax.a.a aVar5 = this.f4749d;
        javax.a.a<com.google.android.datatransport.runtime.scheduling.a.j> aVar6 = this.f;
        this.j = com.google.android.datatransport.runtime.scheduling.jobscheduling.g.a(aVar4, (javax.a.a<com.google.android.datatransport.runtime.backends.e>) aVar5, aVar6, this.h, this.f4746a, aVar6, com.google.android.datatransport.runtime.e.c.b());
        javax.a.a<Executor> aVar7 = this.f4746a;
        javax.a.a<com.google.android.datatransport.runtime.scheduling.a.j> aVar8 = this.f;
        this.k = com.google.android.datatransport.runtime.scheduling.jobscheduling.i.a(aVar7, aVar8, this.h, aVar8);
        this.l = com.google.android.datatransport.runtime.a.a.a.a(s.a(com.google.android.datatransport.runtime.e.c.b(), com.google.android.datatransport.runtime.e.d.b(), this.i, this.j, this.k));
    }

    @Override // com.google.android.datatransport.runtime.r
    q b() {
        return this.l.d();
    }

    @Override // com.google.android.datatransport.runtime.r
    com.google.android.datatransport.runtime.scheduling.a.c c() {
        return this.f.d();
    }

    private static final class a implements r.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f4750a;

        private a() {
        }

        @Override // com.google.android.datatransport.runtime.r.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b(Context context) {
            this.f4750a = (Context) com.google.android.datatransport.runtime.a.a.e.a(context);
            return this;
        }

        @Override // com.google.android.datatransport.runtime.r.a
        public r a() {
            com.google.android.datatransport.runtime.a.a.e.a(this.f4750a, (Class<Context>) Context.class);
            return new d(this.f4750a);
        }
    }
}
