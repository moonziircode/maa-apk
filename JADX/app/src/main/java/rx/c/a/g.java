package rx.c.a;

import java.util.NoSuchElementException;
import rx.Single;
import rx.d;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class g<T> implements Single.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final d.a<T> f18353a;

    public g(d.a<T> aVar) {
        this.f18353a = aVar;
    }

    @Override // rx.b.b
    public void a(rx.h<? super T> hVar) {
        a aVar = new a(hVar);
        hVar.a((j) aVar);
        this.f18353a.a(aVar);
    }

    static final class a<T> extends rx.i<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final rx.h<? super T> f18354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        T f18355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f18356c;

        a(rx.h<? super T> hVar) {
            this.f18354a = hVar;
        }

        @Override // rx.e
        public void b(T t) {
            int i = this.f18356c;
            if (i == 0) {
                this.f18356c = 1;
                this.f18355b = t;
            } else if (i == 1) {
                this.f18356c = 2;
                this.f18354a.a((Throwable) new IndexOutOfBoundsException("The upstream produced more than one value"));
            }
        }

        @Override // rx.e
        public void a(Throwable th) {
            if (this.f18356c == 2) {
                rx.e.c.a(th);
            } else {
                this.f18355b = null;
                this.f18354a.a(th);
            }
        }

        @Override // rx.e
        public void ah_() {
            int i = this.f18356c;
            if (i == 0) {
                this.f18354a.a((Throwable) new NoSuchElementException());
            } else if (i == 1) {
                this.f18356c = 2;
                T t = this.f18355b;
                this.f18355b = null;
                this.f18354a.a(t);
            }
        }
    }
}
