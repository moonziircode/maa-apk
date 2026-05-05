package com.bumptech.glide.load.b;

import android.util.Log;
import androidx.core.f.e;
import com.bumptech.glide.h.a.a;
import com.bumptech.glide.load.b.b.a;
import com.bumptech.glide.load.b.b.h;
import com.bumptech.glide.load.b.h;
import com.bumptech.glide.load.b.p;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class k implements h.a, m, p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f4105a = Log.isLoggable("Engine", 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f4106b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f4107c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.bumptech.glide.load.b.b.h f4108d;
    private final b e;
    private final y f;
    private final c g;
    private final a h;
    private final com.bumptech.glide.load.b.a i;

    public k(com.bumptech.glide.load.b.b.h hVar, a.InterfaceC0100a interfaceC0100a, com.bumptech.glide.load.b.c.a aVar, com.bumptech.glide.load.b.c.a aVar2, com.bumptech.glide.load.b.c.a aVar3, com.bumptech.glide.load.b.c.a aVar4, boolean z) {
        this(hVar, interfaceC0100a, aVar, aVar2, aVar3, aVar4, null, null, null, null, null, null, z);
    }

    k(com.bumptech.glide.load.b.b.h hVar, a.InterfaceC0100a interfaceC0100a, com.bumptech.glide.load.b.c.a aVar, com.bumptech.glide.load.b.c.a aVar2, com.bumptech.glide.load.b.c.a aVar3, com.bumptech.glide.load.b.c.a aVar4, s sVar, o oVar, com.bumptech.glide.load.b.a aVar5, b bVar, a aVar6, y yVar, boolean z) {
        this.f4108d = hVar;
        c cVar = new c(interfaceC0100a);
        this.g = cVar;
        com.bumptech.glide.load.b.a aVar7 = aVar5 == null ? new com.bumptech.glide.load.b.a(z) : aVar5;
        this.i = aVar7;
        aVar7.a(this);
        this.f4107c = oVar == null ? new o() : oVar;
        this.f4106b = sVar == null ? new s() : sVar;
        this.e = bVar == null ? new b(aVar, aVar2, aVar3, aVar4, this, this) : bVar;
        this.h = aVar6 == null ? new a(cVar) : aVar6;
        this.f = yVar == null ? new y() : yVar;
        hVar.a(this);
    }

    public <R> d a(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.g gVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z, boolean z2, com.bumptech.glide.load.i iVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.f.g gVar2, Executor executor) {
        long jA = f4105a ? com.bumptech.glide.h.f.a() : 0L;
        n nVarA = this.f4107c.a(obj, gVar, i, i2, map, cls, cls2, iVar);
        synchronized (this) {
            p<?> pVarA = a(nVarA, z3, jA);
            if (pVarA == null) {
                return a(dVar, obj, gVar, i, i2, cls, cls2, fVar, jVar, map, z, z2, iVar, z3, z4, z5, z6, gVar2, executor, nVarA, jA);
            }
            gVar2.a(pVarA, com.bumptech.glide.load.a.MEMORY_CACHE);
            return null;
        }
    }

    private <R> d a(com.bumptech.glide.d dVar, Object obj, com.bumptech.glide.load.g gVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z, boolean z2, com.bumptech.glide.load.i iVar, boolean z3, boolean z4, boolean z5, boolean z6, com.bumptech.glide.f.g gVar2, Executor executor, n nVar, long j) {
        l<?> lVarA = this.f4106b.a(nVar, z6);
        if (lVarA != null) {
            lVarA.a(gVar2, executor);
            if (f4105a) {
                a("Added to existing load", j, nVar);
            }
            return new d(gVar2, lVarA);
        }
        l<R> lVarA2 = this.e.a(nVar, z3, z4, z5, z6);
        h<R> hVarA = this.h.a(dVar, obj, nVar, gVar, i, i2, cls, cls2, fVar, jVar, map, z, z2, z6, iVar, lVarA2);
        this.f4106b.a((com.bumptech.glide.load.g) nVar, (l<?>) lVarA2);
        lVarA2.a(gVar2, executor);
        lVarA2.b(hVarA);
        if (f4105a) {
            a("Started new load", j, nVar);
        }
        return new d(gVar2, lVarA2);
    }

    private p<?> a(n nVar, boolean z, long j) {
        if (!z) {
            return null;
        }
        p<?> pVarA = a(nVar);
        if (pVarA != null) {
            if (f4105a) {
                a("Loaded resource from active resources", j, nVar);
            }
            return pVarA;
        }
        p<?> pVarB = b(nVar);
        if (pVarB == null) {
            return null;
        }
        if (f4105a) {
            a("Loaded resource from cache", j, nVar);
        }
        return pVarB;
    }

    private static void a(String str, long j, com.bumptech.glide.load.g gVar) {
        Log.v("Engine", str + " in " + com.bumptech.glide.h.f.a(j) + "ms, key: " + gVar);
    }

    private p<?> a(com.bumptech.glide.load.g gVar) {
        p<?> pVarB = this.i.b(gVar);
        if (pVarB != null) {
            pVarB.g();
        }
        return pVarB;
    }

    private p<?> b(com.bumptech.glide.load.g gVar) {
        p<?> pVarC = c(gVar);
        if (pVarC != null) {
            pVarC.g();
            this.i.a(gVar, pVarC);
        }
        return pVarC;
    }

    private p<?> c(com.bumptech.glide.load.g gVar) {
        v<?> vVarA = this.f4108d.a(gVar);
        if (vVarA == null) {
            return null;
        }
        if (vVarA instanceof p) {
            return (p) vVarA;
        }
        return new p<>(vVarA, true, true, gVar, this);
    }

    public void a(v<?> vVar) {
        if (vVar instanceof p) {
            ((p) vVar).h();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // com.bumptech.glide.load.b.m
    public synchronized void a(l<?> lVar, com.bumptech.glide.load.g gVar, p<?> pVar) {
        if (pVar != null) {
            if (pVar.b()) {
                this.i.a(gVar, pVar);
            }
            this.f4106b.b(gVar, lVar);
        } else {
            this.f4106b.b(gVar, lVar);
        }
    }

    @Override // com.bumptech.glide.load.b.m
    public synchronized void a(l<?> lVar, com.bumptech.glide.load.g gVar) {
        this.f4106b.b(gVar, lVar);
    }

    @Override // com.bumptech.glide.load.b.b.h.a
    public void b(v<?> vVar) {
        this.f.a(vVar, true);
    }

    @Override // com.bumptech.glide.load.b.p.a
    public void a(com.bumptech.glide.load.g gVar, p<?> pVar) {
        this.i.a(gVar);
        if (pVar.b()) {
            this.f4108d.b(gVar, pVar);
        } else {
            this.f.a(pVar, false);
        }
    }

    public class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l<?> f4121b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.bumptech.glide.f.g f4122c;

        d(com.bumptech.glide.f.g gVar, l<?> lVar) {
            this.f4122c = gVar;
            this.f4121b = lVar;
        }

        public void a() {
            synchronized (k.this) {
                this.f4121b.c(this.f4122c);
            }
        }
    }

    private static class c implements h.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a.InterfaceC0100a f4118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile com.bumptech.glide.load.b.b.a f4119b;

        c(a.InterfaceC0100a interfaceC0100a) {
            this.f4118a = interfaceC0100a;
        }

        @Override // com.bumptech.glide.load.b.h.d
        public com.bumptech.glide.load.b.b.a a() {
            if (this.f4119b == null) {
                synchronized (this) {
                    if (this.f4119b == null) {
                        this.f4119b = this.f4118a.a();
                    }
                    if (this.f4119b == null) {
                        this.f4119b = new com.bumptech.glide.load.b.b.b();
                    }
                }
            }
            return this.f4119b;
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final h.d f4109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e.a<h<?>> f4110b = com.bumptech.glide.h.a.a.a(150, new a.InterfaceC0097a<h<?>>() { // from class: com.bumptech.glide.load.b.k.a.1
            @Override // com.bumptech.glide.h.a.a.InterfaceC0097a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h<?> b() {
                return new h<>(a.this.f4109a, a.this.f4110b);
            }
        });

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4111c;

        a(h.d dVar) {
            this.f4109a = dVar;
        }

        <R> h<R> a(com.bumptech.glide.d dVar, Object obj, n nVar, com.bumptech.glide.load.g gVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.f fVar, j jVar, Map<Class<?>, com.bumptech.glide.load.m<?>> map, boolean z, boolean z2, boolean z3, com.bumptech.glide.load.i iVar, h.a<R> aVar) {
            h hVar = (h) com.bumptech.glide.h.j.a(this.f4110b.a());
            int i3 = this.f4111c;
            this.f4111c = i3 + 1;
            return hVar.a(dVar, obj, nVar, gVar, i, i2, cls, cls2, fVar, jVar, map, z, z2, z3, iVar, aVar, i3);
        }
    }

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.load.b.c.a f4113a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.b.c.a f4114b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final com.bumptech.glide.load.b.c.a f4115c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final com.bumptech.glide.load.b.c.a f4116d;
        final m e;
        final p.a f;
        final e.a<l<?>> g = com.bumptech.glide.h.a.a.a(150, new a.InterfaceC0097a<l<?>>() { // from class: com.bumptech.glide.load.b.k.b.1
            @Override // com.bumptech.glide.h.a.a.InterfaceC0097a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public l<?> b() {
                return new l<>(b.this.f4113a, b.this.f4114b, b.this.f4115c, b.this.f4116d, b.this.e, b.this.f, b.this.g);
            }
        });

        b(com.bumptech.glide.load.b.c.a aVar, com.bumptech.glide.load.b.c.a aVar2, com.bumptech.glide.load.b.c.a aVar3, com.bumptech.glide.load.b.c.a aVar4, m mVar, p.a aVar5) {
            this.f4113a = aVar;
            this.f4114b = aVar2;
            this.f4115c = aVar3;
            this.f4116d = aVar4;
            this.e = mVar;
            this.f = aVar5;
        }

        <R> l<R> a(com.bumptech.glide.load.g gVar, boolean z, boolean z2, boolean z3, boolean z4) {
            return ((l) com.bumptech.glide.h.j.a(this.g.a())).a(gVar, z, z2, z3, z4);
        }
    }
}
