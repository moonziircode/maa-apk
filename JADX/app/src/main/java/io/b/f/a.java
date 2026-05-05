package io.b.f;

import io.b.b.b;
import io.b.e.h.e;
import io.b.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a<T> implements b, i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i<? super T> f17284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f17285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    b f17286c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f17287d;
    io.b.e.h.a<Object> e;
    volatile boolean f;

    public a(i<? super T> iVar) {
        this(iVar, false);
    }

    public a(i<? super T> iVar, boolean z) {
        this.f17284a = iVar;
        this.f17285b = z;
    }

    @Override // io.b.i
    public void a(b bVar) {
        if (io.b.e.a.b.a(this.f17286c, bVar)) {
            this.f17286c = bVar;
            this.f17284a.a(this);
        }
    }

    @Override // io.b.b.b
    public void a() {
        this.f17286c.a();
    }

    @Override // io.b.i
    public void a_(T t) {
        if (this.f) {
            return;
        }
        if (t == null) {
            this.f17286c.a();
            a(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (this.f17287d) {
                io.b.e.h.a<Object> aVar = this.e;
                if (aVar == null) {
                    aVar = new io.b.e.h.a<>(4);
                    this.e = aVar;
                }
                aVar.a(e.a(t));
                return;
            }
            this.f17287d = true;
            this.f17284a.a_(t);
            b();
        }
    }

    @Override // io.b.i
    public void a(Throwable th) {
        if (this.f) {
            io.b.g.a.a(th);
            return;
        }
        synchronized (this) {
            boolean z = true;
            if (!this.f) {
                if (this.f17287d) {
                    this.f = true;
                    io.b.e.h.a<Object> aVar = this.e;
                    if (aVar == null) {
                        aVar = new io.b.e.h.a<>(4);
                        this.e = aVar;
                    }
                    Object objA = e.a(th);
                    if (this.f17285b) {
                        aVar.a(objA);
                    } else {
                        aVar.b(objA);
                    }
                    return;
                }
                this.f = true;
                this.f17287d = true;
                z = false;
            }
            if (z) {
                io.b.g.a.a(th);
            } else {
                this.f17284a.a(th);
            }
        }
    }

    @Override // io.b.i
    public void U_() {
        if (this.f) {
            return;
        }
        synchronized (this) {
            if (this.f) {
                return;
            }
            if (this.f17287d) {
                io.b.e.h.a<Object> aVar = this.e;
                if (aVar == null) {
                    aVar = new io.b.e.h.a<>(4);
                    this.e = aVar;
                }
                aVar.a(e.a());
                return;
            }
            this.f = true;
            this.f17287d = true;
            this.f17284a.U_();
        }
    }

    void b() {
        io.b.e.h.a<Object> aVar;
        do {
            synchronized (this) {
                aVar = this.e;
                if (aVar == null) {
                    this.f17287d = false;
                    return;
                }
                this.e = null;
            }
        } while (!aVar.a((i) this.f17284a));
    }
}
