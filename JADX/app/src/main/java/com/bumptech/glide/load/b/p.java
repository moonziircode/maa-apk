package com.bumptech.glide.load.b;

/* JADX INFO: loaded from: classes.dex */
class p<Z> implements v<Z> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f4137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final v<Z> f4139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4140d;
    private final com.bumptech.glide.load.g e;
    private int f;
    private boolean g;

    interface a {
        void a(com.bumptech.glide.load.g gVar, p<?> pVar);
    }

    p(v<Z> vVar, boolean z, boolean z2, com.bumptech.glide.load.g gVar, a aVar) {
        this.f4139c = (v) com.bumptech.glide.h.j.a(vVar);
        this.f4137a = z;
        this.f4138b = z2;
        this.e = gVar;
        this.f4140d = (a) com.bumptech.glide.h.j.a(aVar);
    }

    v<Z> a() {
        return this.f4139c;
    }

    boolean b() {
        return this.f4137a;
    }

    @Override // com.bumptech.glide.load.b.v
    public Class<Z> c() {
        return this.f4139c.c();
    }

    @Override // com.bumptech.glide.load.b.v
    public Z d() {
        return this.f4139c.d();
    }

    @Override // com.bumptech.glide.load.b.v
    public int e() {
        return this.f4139c.e();
    }

    @Override // com.bumptech.glide.load.b.v
    public synchronized void f() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.f4138b) {
            this.f4139c.f();
        }
    }

    synchronized void g() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    void h() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.f4140d.a(this.e, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f4137a + ", listener=" + this.f4140d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.f4139c + '}';
    }
}
