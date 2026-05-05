package rx.f;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import rx.d;
import rx.e;
import rx.f;
import rx.i;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a<T> extends c<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b<T> f18461b;

    public static <T> a<T> b() {
        return new a<>(new b());
    }

    protected a(b<T> bVar) {
        super(bVar);
        this.f18461b = bVar;
    }

    @Override // rx.e
    public void b(T t) {
        this.f18461b.b(t);
    }

    @Override // rx.e
    public void a(Throwable th) {
        this.f18461b.a(th);
    }

    @Override // rx.e
    public void ah_() {
        this.f18461b.ah_();
    }

    static final class b<T> extends AtomicReference<C0291a<T>[]> implements d.a<T>, e<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0291a[] f18465a = new C0291a[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final C0291a[] f18466b = new C0291a[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Throwable f18467c;

        public b() {
            lazySet(f18465a);
        }

        @Override // rx.b.b
        public void a(i<? super T> iVar) {
            C0291a<T> c0291a = new C0291a<>(this, iVar);
            iVar.a((j) c0291a);
            iVar.a((f) c0291a);
            if (a((C0291a) c0291a)) {
                if (c0291a.b()) {
                    b((C0291a) c0291a);
                }
            } else {
                Throwable th = this.f18467c;
                if (th != null) {
                    iVar.a(th);
                } else {
                    iVar.ah_();
                }
            }
        }

        boolean a(C0291a<T> c0291a) {
            C0291a<T>[] c0291aArr;
            C0291a[] c0291aArr2;
            do {
                c0291aArr = get();
                if (c0291aArr == f18466b) {
                    return false;
                }
                int length = c0291aArr.length;
                c0291aArr2 = new C0291a[length + 1];
                System.arraycopy(c0291aArr, 0, c0291aArr2, 0, length);
                c0291aArr2[length] = c0291a;
            } while (!compareAndSet(c0291aArr, c0291aArr2));
            return true;
        }

        void b(C0291a<T> c0291a) {
            C0291a<T>[] c0291aArr;
            C0291a[] c0291aArr2;
            do {
                c0291aArr = get();
                if (c0291aArr == f18466b || c0291aArr == f18465a) {
                    return;
                }
                int length = c0291aArr.length;
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (c0291aArr[i2] == c0291a) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    c0291aArr2 = f18465a;
                } else {
                    C0291a[] c0291aArr3 = new C0291a[length - 1];
                    System.arraycopy(c0291aArr, 0, c0291aArr3, 0, i);
                    System.arraycopy(c0291aArr, i + 1, c0291aArr3, i, (length - i) - 1);
                    c0291aArr2 = c0291aArr3;
                }
            } while (!compareAndSet(c0291aArr, c0291aArr2));
        }

        @Override // rx.e
        public void b(T t) {
            for (C0291a<T> c0291a : get()) {
                c0291a.b(t);
            }
        }

        @Override // rx.e
        public void a(Throwable th) {
            this.f18467c = th;
            ArrayList arrayList = null;
            for (C0291a<T> c0291a : getAndSet(f18466b)) {
                try {
                    c0291a.a(th);
                } catch (Throwable th2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    arrayList.add(th2);
                }
            }
            rx.a.b.a(arrayList);
        }

        @Override // rx.e
        public void ah_() {
            for (C0291a<T> c0291a : getAndSet(f18466b)) {
                c0291a.ah_();
            }
        }
    }

    /* JADX INFO: renamed from: rx.f.a$a, reason: collision with other inner class name */
    static final class C0291a<T> extends AtomicLong implements e<T>, f, j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T> f18462a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final i<? super T> f18463b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f18464c;

        public C0291a(b<T> bVar, i<? super T> iVar) {
            this.f18462a = bVar;
            this.f18463b = iVar;
        }

        @Override // rx.f
        public void a(long j) {
            long j2;
            if (rx.c.a.a.a(j)) {
                do {
                    j2 = get();
                    if (j2 == Long.MIN_VALUE) {
                        return;
                    }
                } while (!compareAndSet(j2, rx.c.a.a.a(j2, j)));
            }
        }

        @Override // rx.j
        public boolean b() {
            return get() == Long.MIN_VALUE;
        }

        @Override // rx.j
        public void ag_() {
            if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
                this.f18462a.b((C0291a) this);
            }
        }

        @Override // rx.e
        public void b(T t) {
            long j = get();
            if (j != Long.MIN_VALUE) {
                long j2 = this.f18464c;
                if (j != j2) {
                    this.f18464c = j2 + 1;
                    this.f18463b.b(t);
                } else {
                    ag_();
                    this.f18463b.a(new rx.a.c("PublishSubject: could not emit value due to lack of requests"));
                }
            }
        }

        @Override // rx.e
        public void a(Throwable th) {
            if (get() != Long.MIN_VALUE) {
                this.f18463b.a(th);
            }
        }

        @Override // rx.e
        public void ah_() {
            if (get() != Long.MIN_VALUE) {
                this.f18463b.ah_();
            }
        }
    }
}
