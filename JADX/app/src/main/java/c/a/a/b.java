package c.a.a;

import c.m;
import io.b.i;

/* JADX INFO: loaded from: classes.dex */
final class b<T> extends io.b.g<m<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.b<T> f3460a;

    b(c.b<T> bVar) {
        this.f3460a = bVar;
    }

    @Override // io.b.g
    protected void b(i<? super m<T>> iVar) {
        c.b<T> bVarClone = this.f3460a.clone();
        a aVar = new a(bVarClone, iVar);
        iVar.a(aVar);
        bVarClone.a(aVar);
    }

    private static final class a<T> implements c.d<T>, io.b.b.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f3461a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c.b<?> f3462b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final i<? super m<T>> f3463c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private volatile boolean f3464d;

        a(c.b<?> bVar, i<? super m<T>> iVar) {
            this.f3462b = bVar;
            this.f3463c = iVar;
        }

        @Override // c.d
        public void a(c.b<T> bVar, m<T> mVar) {
            if (this.f3464d) {
                return;
            }
            try {
                this.f3463c.a_(mVar);
                if (this.f3464d) {
                    return;
                }
                this.f3461a = true;
                this.f3463c.U_();
            } catch (Throwable th) {
                if (this.f3461a) {
                    io.b.g.a.a(th);
                    return;
                }
                if (this.f3464d) {
                    return;
                }
                try {
                    this.f3463c.a(th);
                } catch (Throwable th2) {
                    io.b.c.b.b(th2);
                    io.b.g.a.a(new io.b.c.a(th, th2));
                }
            }
        }

        @Override // c.d
        public void a(c.b<T> bVar, Throwable th) {
            if (bVar.c()) {
                return;
            }
            try {
                this.f3463c.a(th);
            } catch (Throwable th2) {
                io.b.c.b.b(th2);
                io.b.g.a.a(new io.b.c.a(th, th2));
            }
        }

        @Override // io.b.b.b
        public void a() {
            this.f3464d = true;
            this.f3462b.b();
        }
    }
}
