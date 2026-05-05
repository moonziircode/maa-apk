package com.bumptech.glide.f;

import com.bumptech.glide.f.d;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f3845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile c f3846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f3847d;
    private d.a e = d.a.CLEARED;
    private d.a f = d.a.CLEARED;

    public b(Object obj, d dVar) {
        this.f3844a = obj;
        this.f3845b = dVar;
    }

    public void a(c cVar, c cVar2) {
        this.f3846c = cVar;
        this.f3847d = cVar2;
    }

    @Override // com.bumptech.glide.f.c
    public void a() {
        synchronized (this.f3844a) {
            if (this.e != d.a.RUNNING) {
                this.e = d.a.RUNNING;
                this.f3846c.a();
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public void b() {
        synchronized (this.f3844a) {
            this.e = d.a.CLEARED;
            this.f3846c.b();
            if (this.f != d.a.CLEARED) {
                this.f = d.a.CLEARED;
                this.f3847d.b();
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public void c() {
        synchronized (this.f3844a) {
            if (this.e == d.a.RUNNING) {
                this.e = d.a.PAUSED;
                this.f3846c.c();
            }
            if (this.f == d.a.RUNNING) {
                this.f = d.a.PAUSED;
                this.f3847d.c();
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public boolean d() {
        boolean z;
        synchronized (this.f3844a) {
            z = this.e == d.a.RUNNING || this.f == d.a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean e() {
        boolean z;
        synchronized (this.f3844a) {
            z = this.e == d.a.SUCCESS || this.f == d.a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean f() {
        boolean z;
        synchronized (this.f3844a) {
            z = this.e == d.a.CLEARED && this.f == d.a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean a(c cVar) {
        if (!(cVar instanceof b)) {
            return false;
        }
        b bVar = (b) cVar;
        return this.f3846c.a(bVar.f3846c) && this.f3847d.a(bVar.f3847d);
    }

    @Override // com.bumptech.glide.f.d
    public boolean b(c cVar) {
        boolean z;
        synchronized (this.f3844a) {
            z = i() && g(cVar);
        }
        return z;
    }

    private boolean i() {
        d dVar = this.f3845b;
        return dVar == null || dVar.b(this);
    }

    @Override // com.bumptech.glide.f.d
    public boolean c(c cVar) {
        boolean z;
        synchronized (this.f3844a) {
            z = k() && g(cVar);
        }
        return z;
    }

    @Override // com.bumptech.glide.f.d
    public boolean d(c cVar) {
        boolean z;
        synchronized (this.f3844a) {
            z = j() && g(cVar);
        }
        return z;
    }

    private boolean j() {
        d dVar = this.f3845b;
        return dVar == null || dVar.d(this);
    }

    private boolean k() {
        d dVar = this.f3845b;
        return dVar == null || dVar.c(this);
    }

    private boolean g(c cVar) {
        return cVar.equals(this.f3846c) || (this.e == d.a.FAILED && cVar.equals(this.f3847d));
    }

    @Override // com.bumptech.glide.f.c, com.bumptech.glide.f.d
    public boolean g() {
        boolean z;
        synchronized (this.f3844a) {
            z = this.f3846c.g() || this.f3847d.g();
        }
        return z;
    }

    @Override // com.bumptech.glide.f.d
    public void e(c cVar) {
        synchronized (this.f3844a) {
            if (cVar.equals(this.f3846c)) {
                this.e = d.a.SUCCESS;
            } else if (cVar.equals(this.f3847d)) {
                this.f = d.a.SUCCESS;
            }
            d dVar = this.f3845b;
            if (dVar != null) {
                dVar.e(this);
            }
        }
    }

    @Override // com.bumptech.glide.f.d
    public void f(c cVar) {
        synchronized (this.f3844a) {
            if (!cVar.equals(this.f3847d)) {
                this.e = d.a.FAILED;
                if (this.f != d.a.RUNNING) {
                    this.f = d.a.RUNNING;
                    this.f3847d.a();
                }
                return;
            }
            this.f = d.a.FAILED;
            d dVar = this.f3845b;
            if (dVar != null) {
                dVar.f(this);
            }
        }
    }

    @Override // com.bumptech.glide.f.d
    public d h() {
        d dVarH;
        synchronized (this.f3844a) {
            d dVar = this.f3845b;
            dVarH = dVar != null ? dVar.h() : this;
        }
        return dVarH;
    }
}
