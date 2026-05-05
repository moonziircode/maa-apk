package com.bumptech.glide.load.b;

import androidx.core.f.e;
import com.bumptech.glide.h.a.a;
import com.bumptech.glide.load.b.h;
import com.bumptech.glide.load.b.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class l<R> implements a.c, h.a<R> {
    private static final c e = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final e f4123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    com.bumptech.glide.load.a f4124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    q f4125c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p<?> f4126d;
    private final com.bumptech.glide.h.a.c f;
    private final p.a g;
    private final e.a<l<?>> h;
    private final c i;
    private final m j;
    private final com.bumptech.glide.load.b.c.a k;
    private final com.bumptech.glide.load.b.c.a l;
    private final com.bumptech.glide.load.b.c.a m;
    private final com.bumptech.glide.load.b.c.a n;
    private final AtomicInteger o;
    private com.bumptech.glide.load.g p;
    private boolean q;
    private boolean r;
    private boolean s;
    private boolean t;
    private v<?> u;
    private boolean v;
    private boolean w;
    private h<R> x;
    private volatile boolean y;

    l(com.bumptech.glide.load.b.c.a aVar, com.bumptech.glide.load.b.c.a aVar2, com.bumptech.glide.load.b.c.a aVar3, com.bumptech.glide.load.b.c.a aVar4, m mVar, p.a aVar5, e.a<l<?>> aVar6) {
        this(aVar, aVar2, aVar3, aVar4, mVar, aVar5, aVar6, e);
    }

    l(com.bumptech.glide.load.b.c.a aVar, com.bumptech.glide.load.b.c.a aVar2, com.bumptech.glide.load.b.c.a aVar3, com.bumptech.glide.load.b.c.a aVar4, m mVar, p.a aVar5, e.a<l<?>> aVar6, c cVar) {
        this.f4123a = new e();
        this.f = com.bumptech.glide.h.a.c.a();
        this.o = new AtomicInteger();
        this.k = aVar;
        this.l = aVar2;
        this.m = aVar3;
        this.n = aVar4;
        this.j = mVar;
        this.g = aVar5;
        this.h = aVar6;
        this.i = cVar;
    }

    synchronized l<R> a(com.bumptech.glide.load.g gVar, boolean z, boolean z2, boolean z3, boolean z4) {
        this.p = gVar;
        this.q = z;
        this.r = z2;
        this.s = z3;
        this.t = z4;
        return this;
    }

    public synchronized void b(h<R> hVar) {
        this.x = hVar;
        (hVar.a() ? this.k : g()).execute(hVar);
    }

    synchronized void a(com.bumptech.glide.f.g gVar, Executor executor) {
        this.f.b();
        this.f4123a.a(gVar, executor);
        boolean z = true;
        if (this.v) {
            a(1);
            executor.execute(new b(gVar));
        } else if (this.w) {
            a(1);
            executor.execute(new a(gVar));
        } else {
            if (this.y) {
                z = false;
            }
            com.bumptech.glide.h.j.a(z, "Cannot add callbacks to a cancelled EngineJob");
        }
    }

    void a(com.bumptech.glide.f.g gVar) {
        try {
            gVar.a(this.f4126d, this.f4124b);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.b.b(th);
        }
    }

    void b(com.bumptech.glide.f.g gVar) {
        try {
            gVar.a(this.f4125c);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.b.b(th);
        }
    }

    synchronized void c(com.bumptech.glide.f.g gVar) {
        this.f.b();
        this.f4123a.a(gVar);
        if (this.f4123a.a()) {
            b();
            if ((this.v || this.w) && this.o.get() == 0) {
                i();
            }
        }
    }

    boolean a() {
        return this.t;
    }

    private com.bumptech.glide.load.b.c.a g() {
        if (this.r) {
            return this.m;
        }
        return this.s ? this.n : this.l;
    }

    void b() {
        if (h()) {
            return;
        }
        this.y = true;
        this.x.b();
        this.j.a(this, this.p);
    }

    private boolean h() {
        return this.w || this.v || this.y;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    void c() {
        synchronized (this) {
            this.f.b();
            if (this.y) {
                this.u.f();
                i();
                return;
            }
            if (this.f4123a.a()) {
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            }
            if (this.v) {
                throw new IllegalStateException("Already have resource");
            }
            this.f4126d = this.i.a(this.u, this.q, this.p, this.g);
            this.v = true;
            e eVarD = this.f4123a.d();
            a(eVarD.b() + 1);
            this.j.a(this, this.p, this.f4126d);
            for (d dVar : eVarD) {
                dVar.f4132b.execute(new b(dVar.f4131a));
            }
            e();
        }
    }

    synchronized void a(int i) {
        p<?> pVar;
        com.bumptech.glide.h.j.a(h(), "Not yet complete!");
        if (this.o.getAndAdd(i) == 0 && (pVar = this.f4126d) != null) {
            pVar.g();
        }
    }

    void e() {
        p<?> pVar;
        synchronized (this) {
            this.f.b();
            com.bumptech.glide.h.j.a(h(), "Not yet complete!");
            int iDecrementAndGet = this.o.decrementAndGet();
            com.bumptech.glide.h.j.a(iDecrementAndGet >= 0, "Can't decrement below 0");
            if (iDecrementAndGet == 0) {
                pVar = this.f4126d;
                i();
            } else {
                pVar = null;
            }
        }
        if (pVar != null) {
            pVar.h();
        }
    }

    private synchronized void i() {
        if (this.p == null) {
            throw new IllegalArgumentException();
        }
        this.f4123a.c();
        this.p = null;
        this.f4126d = null;
        this.u = null;
        this.w = false;
        this.y = false;
        this.v = false;
        this.x.a(false);
        this.x = null;
        this.f4125c = null;
        this.f4124b = null;
        this.h.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.b.h.a
    public void a(v<R> vVar, com.bumptech.glide.load.a aVar) {
        synchronized (this) {
            this.u = vVar;
            this.f4124b = aVar;
        }
        c();
    }

    @Override // com.bumptech.glide.load.b.h.a
    public void a(q qVar) {
        synchronized (this) {
            this.f4125c = qVar;
        }
        f();
    }

    @Override // com.bumptech.glide.load.b.h.a
    public void a(h<?> hVar) {
        g().execute(hVar);
    }

    void f() {
        synchronized (this) {
            this.f.b();
            if (this.y) {
                i();
                return;
            }
            if (this.f4123a.a()) {
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            }
            if (this.w) {
                throw new IllegalStateException("Already failed once");
            }
            this.w = true;
            com.bumptech.glide.load.g gVar = this.p;
            e eVarD = this.f4123a.d();
            a(eVarD.b() + 1);
            this.j.a(this, gVar, null);
            for (d dVar : eVarD) {
                dVar.f4132b.execute(new a(dVar.f4131a));
            }
            e();
        }
    }

    @Override // com.bumptech.glide.h.a.a.c
    public com.bumptech.glide.h.a.c e_() {
        return this.f;
    }

    private class a implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.f.g f4128b;

        a(com.bumptech.glide.f.g gVar) {
            this.f4128b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f4128b.h()) {
                synchronized (l.this) {
                    if (l.this.f4123a.b(this.f4128b)) {
                        l.this.b(this.f4128b);
                    }
                    l.this.e();
                }
            }
        }
    }

    private class b implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.f.g f4130b;

        b(com.bumptech.glide.f.g gVar) {
            this.f4130b = gVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f4130b.h()) {
                synchronized (l.this) {
                    if (l.this.f4123a.b(this.f4130b)) {
                        l.this.f4126d.g();
                        l.this.a(this.f4130b);
                        l.this.c(this.f4130b);
                    }
                    l.this.e();
                }
            }
        }
    }

    static final class e implements Iterable<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<d> f4133a;

        e() {
            this(new ArrayList(2));
        }

        e(List<d> list) {
            this.f4133a = list;
        }

        void a(com.bumptech.glide.f.g gVar, Executor executor) {
            this.f4133a.add(new d(gVar, executor));
        }

        void a(com.bumptech.glide.f.g gVar) {
            this.f4133a.remove(c(gVar));
        }

        boolean b(com.bumptech.glide.f.g gVar) {
            return this.f4133a.contains(c(gVar));
        }

        boolean a() {
            return this.f4133a.isEmpty();
        }

        int b() {
            return this.f4133a.size();
        }

        void c() {
            this.f4133a.clear();
        }

        e d() {
            return new e(new ArrayList(this.f4133a));
        }

        private static d c(com.bumptech.glide.f.g gVar) {
            return new d(gVar, com.bumptech.glide.h.e.b());
        }

        @Override // java.lang.Iterable
        public Iterator<d> iterator() {
            return this.f4133a.iterator();
        }
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final com.bumptech.glide.f.g f4131a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f4132b;

        d(com.bumptech.glide.f.g gVar, Executor executor) {
            this.f4131a = gVar;
            this.f4132b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f4131a.equals(((d) obj).f4131a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4131a.hashCode();
        }
    }

    static class c {
        c() {
        }

        public <R> p<R> a(v<R> vVar, boolean z, com.bumptech.glide.load.g gVar, p.a aVar) {
            return new p<>(vVar, z, true, gVar, aVar);
        }
    }
}
