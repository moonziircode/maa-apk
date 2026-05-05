package c.a.a;

import c.m;
import io.b.i;

/* JADX INFO: loaded from: classes.dex */
final class a<T> extends io.b.g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.b.g<m<T>> f3457a;

    a(io.b.g<m<T>> gVar) {
        this.f3457a = gVar;
    }

    @Override // io.b.g
    protected void b(i<? super T> iVar) {
        this.f3457a.a(new C0084a(iVar));
    }

    /* JADX INFO: renamed from: c.a.a.a$a, reason: collision with other inner class name */
    private static class C0084a<R> implements i<m<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i<? super R> f3458a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f3459b;

        C0084a(i<? super R> iVar) {
            this.f3458a = iVar;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            this.f3458a.a(bVar);
        }

        @Override // io.b.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void a_(m<R> mVar) {
            if (mVar.d()) {
                this.f3458a.a_(mVar.e());
                return;
            }
            this.f3459b = true;
            d dVar = new d(mVar);
            try {
                this.f3458a.a(dVar);
            } catch (Throwable th) {
                io.b.c.b.b(th);
                io.b.g.a.a(new io.b.c.a(dVar, th));
            }
        }

        @Override // io.b.i
        public void U_() {
            if (this.f3459b) {
                return;
            }
            this.f3458a.U_();
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (!this.f3459b) {
                this.f3458a.a(th);
                return;
            }
            AssertionError assertionError = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
            assertionError.initCause(th);
            io.b.g.a.a(assertionError);
        }
    }
}
