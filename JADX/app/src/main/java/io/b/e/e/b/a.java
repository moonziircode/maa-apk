package io.b.e.e.b;

import io.b.b.b;
import io.b.c;
import io.b.d;
import io.b.g;
import io.b.h;
import io.b.i;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a<R> extends g<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d f17130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final h<? extends R> f17131b;

    public a(d dVar, h<? extends R> hVar) {
        this.f17130a = dVar;
        this.f17131b = hVar;
    }

    @Override // io.b.g
    protected void b(i<? super R> iVar) {
        C0260a c0260a = new C0260a(iVar, this.f17131b);
        iVar.a(c0260a);
        this.f17130a.a(c0260a);
    }

    /* JADX INFO: renamed from: io.b.e.e.b.a$a, reason: collision with other inner class name */
    static final class C0260a<R> extends AtomicReference<b> implements b, c, i<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i<? super R> f17132a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        h<? extends R> f17133b;

        C0260a(i<? super R> iVar, h<? extends R> hVar) {
            this.f17133b = hVar;
            this.f17132a = iVar;
        }

        @Override // io.b.i
        public void a_(R r) {
            this.f17132a.a_(r);
        }

        @Override // io.b.c, io.b.i
        public void a(Throwable th) {
            this.f17132a.a(th);
        }

        @Override // io.b.c, io.b.i
        public void U_() {
            h<? extends R> hVar = this.f17133b;
            if (hVar == null) {
                this.f17132a.U_();
            } else {
                this.f17133b = null;
                hVar.a(this);
            }
        }

        @Override // io.b.b.b
        public void a() {
            io.b.e.a.b.a(this);
        }

        @Override // io.b.c, io.b.i
        public void a(b bVar) {
            io.b.e.a.b.c(this, bVar);
        }
    }
}
