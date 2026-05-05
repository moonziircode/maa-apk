package com.bumptech.glide.load.b;

import androidx.core.f.e;
import com.bumptech.glide.h.a.a;

/* JADX INFO: loaded from: classes.dex */
final class u<Z> implements a.c, v<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e.a<u<?>> f4153a = com.bumptech.glide.h.a.a.a(20, new a.InterfaceC0097a<u<?>>() { // from class: com.bumptech.glide.load.b.u.1
        @Override // com.bumptech.glide.h.a.a.InterfaceC0097a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public u<?> b() {
            return new u<>();
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.h.a.c f4154b = com.bumptech.glide.h.a.c.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private v<Z> f4155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4156d;
    private boolean e;

    static <Z> u<Z> a(v<Z> vVar) {
        u<Z> uVar = (u) com.bumptech.glide.h.j.a(f4153a.a());
        uVar.b(vVar);
        return uVar;
    }

    u() {
    }

    private void b(v<Z> vVar) {
        this.e = false;
        this.f4156d = true;
        this.f4155c = vVar;
    }

    private void b() {
        this.f4155c = null;
        f4153a.a(this);
    }

    synchronized void a() {
        this.f4154b.b();
        if (!this.f4156d) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f4156d = false;
        if (this.e) {
            f();
        }
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<Z> c() {
        return this.f4155c.c();
    }

    @Override // com.bumptech.glide.load.b.v
    public Z d() {
        return this.f4155c.d();
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return this.f4155c.e();
    }

    @Override // com.bumptech.glide.load.b.v
    public synchronized void f() {
        this.f4154b.b();
        this.e = true;
        if (!this.f4156d) {
            this.f4155c.f();
            b();
        }
    }

    @Override // com.bumptech.glide.h.a.a.c
    public com.bumptech.glide.h.a.c e_() {
        return this.f4154b;
    }
}
