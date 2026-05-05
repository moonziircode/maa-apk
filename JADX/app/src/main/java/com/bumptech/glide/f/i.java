package com.bumptech.glide.f;

import com.bumptech.glide.f.d;

/* JADX INFO: loaded from: classes.dex */
public class i implements c, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f3869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile c f3871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile c f3872d;
    private d.a e = d.a.CLEARED;
    private d.a f = d.a.CLEARED;
    private boolean g;

    public i(Object obj, d dVar) {
        this.f3870b = obj;
        this.f3869a = dVar;
    }

    public void a(c cVar, c cVar2) {
        this.f3871c = cVar;
        this.f3872d = cVar2;
    }

    @Override // com.bumptech.glide.f.d
    public boolean b(c cVar) {
        boolean z;
        synchronized (this.f3870b) {
            z = i() && (cVar.equals(this.f3871c) || this.e != d.a.SUCCESS);
        }
        return z;
    }

    private boolean i() {
        d dVar = this.f3869a;
        return dVar == null || dVar.b(this);
    }

    @Override // com.bumptech.glide.f.d
    public boolean c(c cVar) {
        boolean z;
        synchronized (this.f3870b) {
            z = k() && cVar.equals(this.f3871c) && !g();
        }
        return z;
    }

    @Override // com.bumptech.glide.f.d
    public boolean d(c cVar) {
        boolean z;
        synchronized (this.f3870b) {
            z = j() && cVar.equals(this.f3871c) && this.e != d.a.PAUSED;
        }
        return z;
    }

    private boolean j() {
        d dVar = this.f3869a;
        return dVar == null || dVar.d(this);
    }

    private boolean k() {
        d dVar = this.f3869a;
        return dVar == null || dVar.c(this);
    }

    @Override // com.bumptech.glide.f.c, com.bumptech.glide.f.d
    public boolean g() {
        boolean z;
        synchronized (this.f3870b) {
            z = this.f3872d.g() || this.f3871c.g();
        }
        return z;
    }

    @Override // com.bumptech.glide.f.d
    public void e(c cVar) {
        synchronized (this.f3870b) {
            if (cVar.equals(this.f3872d)) {
                this.f = d.a.SUCCESS;
                return;
            }
            this.e = d.a.SUCCESS;
            d dVar = this.f3869a;
            if (dVar != null) {
                dVar.e(this);
            }
            if (!this.f.a()) {
                this.f3872d.b();
            }
        }
    }

    @Override // com.bumptech.glide.f.d
    public void f(c cVar) {
        synchronized (this.f3870b) {
            if (!cVar.equals(this.f3871c)) {
                this.f = d.a.FAILED;
                return;
            }
            this.e = d.a.FAILED;
            d dVar = this.f3869a;
            if (dVar != null) {
                dVar.f(this);
            }
        }
    }

    @Override // com.bumptech.glide.f.d
    public d h() {
        d dVarH;
        synchronized (this.f3870b) {
            d dVar = this.f3869a;
            dVarH = dVar != null ? dVar.h() : this;
        }
        return dVarH;
    }

    @Override // com.bumptech.glide.f.c
    public void a() {
        synchronized (this.f3870b) {
            this.g = true;
            try {
                if (this.e != d.a.SUCCESS && this.f != d.a.RUNNING) {
                    this.f = d.a.RUNNING;
                    this.f3872d.a();
                }
                if (this.g && this.e != d.a.RUNNING) {
                    this.e = d.a.RUNNING;
                    this.f3871c.a();
                }
            } finally {
                this.g = false;
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public void b() {
        synchronized (this.f3870b) {
            this.g = false;
            this.e = d.a.CLEARED;
            this.f = d.a.CLEARED;
            this.f3872d.b();
            this.f3871c.b();
        }
    }

    @Override // com.bumptech.glide.f.c
    public void c() {
        synchronized (this.f3870b) {
            if (!this.f.a()) {
                this.f = d.a.PAUSED;
                this.f3872d.c();
            }
            if (!this.e.a()) {
                this.e = d.a.PAUSED;
                this.f3871c.c();
            }
        }
    }

    @Override // com.bumptech.glide.f.c
    public boolean d() {
        boolean z;
        synchronized (this.f3870b) {
            z = this.e == d.a.RUNNING;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean e() {
        boolean z;
        synchronized (this.f3870b) {
            z = this.e == d.a.SUCCESS;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean f() {
        boolean z;
        synchronized (this.f3870b) {
            z = this.e == d.a.CLEARED;
        }
        return z;
    }

    @Override // com.bumptech.glide.f.c
    public boolean a(c cVar) {
        if (!(cVar instanceof i)) {
            return false;
        }
        i iVar = (i) cVar;
        if (this.f3871c == null) {
            if (iVar.f3871c != null) {
                return false;
            }
        } else if (!this.f3871c.a(iVar.f3871c)) {
            return false;
        }
        if (this.f3872d == null) {
            if (iVar.f3872d != null) {
                return false;
            }
        } else if (!this.f3872d.a(iVar.f3872d)) {
            return false;
        }
        return true;
    }
}
