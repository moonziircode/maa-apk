package c.a.a;

import c.m;
import io.b.i;

/* JADX INFO: loaded from: classes.dex */
final class f<T> extends io.b.g<e<T>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.b.g<m<T>> f3470a;

    f(io.b.g<m<T>> gVar) {
        this.f3470a = gVar;
    }

    @Override // io.b.g
    protected void b(i<? super e<T>> iVar) {
        this.f3470a.a(new a(iVar));
    }

    private static class a<R> implements i<m<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i<? super e<R>> f3471a;

        a(i<? super e<R>> iVar) {
            this.f3471a = iVar;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            this.f3471a.a(bVar);
        }

        @Override // io.b.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void a_(m<R> mVar) {
            this.f3471a.a_(e.a(mVar));
        }

        @Override // io.b.i
        public void a(Throwable th) {
            try {
                this.f3471a.a_(e.a(th));
                this.f3471a.U_();
            } catch (Throwable th2) {
                try {
                    this.f3471a.a(th2);
                } catch (Throwable th3) {
                    io.b.c.b.b(th3);
                    io.b.g.a.a(new io.b.c.a(th2, th3));
                }
            }
        }

        @Override // io.b.i
        public void U_() {
            this.f3471a.U_();
        }
    }
}
