package io.b.e.d;

import io.b.d.d;
import io.b.i;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class c<T> extends AtomicReference<io.b.b.b> implements io.b.b.b, i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d<? super T> f17121a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d<? super Throwable> f17122b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.b.d.a f17123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final d<? super io.b.b.b> f17124d;

    public c(d<? super T> dVar, d<? super Throwable> dVar2, io.b.d.a aVar, d<? super io.b.b.b> dVar3) {
        this.f17121a = dVar;
        this.f17122b = dVar2;
        this.f17123c = aVar;
        this.f17124d = dVar3;
    }

    @Override // io.b.i
    public void a(io.b.b.b bVar) {
        if (io.b.e.a.b.b(this, bVar)) {
            try {
                this.f17124d.a(this);
            } catch (Throwable th) {
                io.b.c.b.b(th);
                bVar.a();
                a(th);
            }
        }
    }

    @Override // io.b.i
    public void a_(T t) {
        if (b()) {
            return;
        }
        try {
            this.f17121a.a(t);
        } catch (Throwable th) {
            io.b.c.b.b(th);
            get().a();
            a(th);
        }
    }

    @Override // io.b.i
    public void a(Throwable th) {
        if (!b()) {
            lazySet(io.b.e.a.b.DISPOSED);
            try {
                this.f17122b.a(th);
                return;
            } catch (Throwable th2) {
                io.b.c.b.b(th2);
                io.b.g.a.a(new io.b.c.a(th, th2));
                return;
            }
        }
        io.b.g.a.a(th);
    }

    @Override // io.b.i
    public void U_() {
        if (b()) {
            return;
        }
        lazySet(io.b.e.a.b.DISPOSED);
        try {
            this.f17123c.a();
        } catch (Throwable th) {
            io.b.c.b.b(th);
            io.b.g.a.a(th);
        }
    }

    @Override // io.b.b.b
    public void a() {
        io.b.e.a.b.a(this);
    }

    public boolean b() {
        return get() == io.b.e.a.b.DISPOSED;
    }
}
