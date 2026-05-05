package c.a.a;

import c.m;
import io.b.i;

/* JADX INFO: loaded from: classes.dex */
final class c<T> extends io.b.g<m<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.b<T> f3465a;

    c(c.b<T> bVar) {
        this.f3465a = bVar;
    }

    @Override // io.b.g
    protected void b(i<? super m<T>> iVar) {
        boolean z;
        c.b<T> bVarClone = this.f3465a.clone();
        a aVar = new a(bVarClone);
        iVar.a(aVar);
        try {
            m<T> mVarA = bVarClone.a();
            if (!aVar.b()) {
                iVar.a_(mVarA);
            }
            if (aVar.b()) {
                return;
            }
            try {
                iVar.U_();
            } catch (Throwable th) {
                th = th;
                z = true;
                io.b.c.b.b(th);
                if (z) {
                    io.b.g.a.a(th);
                    return;
                }
                if (aVar.b()) {
                    return;
                }
                try {
                    iVar.a(th);
                } catch (Throwable th2) {
                    io.b.c.b.b(th2);
                    io.b.g.a.a(new io.b.c.a(th, th2));
                }
            }
        } catch (Throwable th3) {
            th = th3;
            z = false;
        }
    }

    private static final class a implements io.b.b.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c.b<?> f3466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f3467b;

        a(c.b<?> bVar) {
            this.f3466a = bVar;
        }

        @Override // io.b.b.b
        public void a() {
            this.f3467b = true;
            this.f3466a.b();
        }

        public boolean b() {
            return this.f3467b;
        }
    }
}
