package io.b.e.e.c;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class e<T, U> extends io.b.e.e.c.a<T, U> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.b.d.e<? super T, ? extends io.b.h<? extends U>> f17158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f17159c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f17160d;
    final int e;

    public e(io.b.h<T> hVar, io.b.d.e<? super T, ? extends io.b.h<? extends U>> eVar, boolean z, int i, int i2) {
        super(hVar);
        this.f17158b = eVar;
        this.f17159c = z;
        this.f17160d = i;
        this.e = i2;
    }

    @Override // io.b.g
    public void b(io.b.i<? super U> iVar) {
        if (i.a(this.f17134a, iVar, this.f17158b)) {
            return;
        }
        this.f17134a.a(new b(iVar, this.f17158b, this.f17159c, this.f17160d, this.e));
    }

    static final class b<T, U> extends AtomicInteger implements io.b.b.b, io.b.i<T> {
        static final a<?, ?>[] k = new a[0];
        static final a<?, ?>[] l = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super U> f17165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.d.e<? super T, ? extends io.b.h<? extends U>> f17166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f17167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f17168d;
        final int e;
        volatile io.b.e.c.d<U> f;
        volatile boolean g;
        final io.b.e.h.b h = new io.b.e.h.b();
        volatile boolean i;
        final AtomicReference<a<?, ?>[]> j;
        io.b.b.b m;
        long n;
        long o;
        int p;
        Queue<io.b.h<? extends U>> q;
        int r;

        b(io.b.i<? super U> iVar, io.b.d.e<? super T, ? extends io.b.h<? extends U>> eVar, boolean z, int i, int i2) {
            this.f17165a = iVar;
            this.f17166b = eVar;
            this.f17167c = z;
            this.f17168d = i;
            this.e = i2;
            if (i != Integer.MAX_VALUE) {
                this.q = new ArrayDeque(i);
            }
            this.j = new AtomicReference<>(k);
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.a(this.m, bVar)) {
                this.m = bVar;
                this.f17165a.a(this);
            }
        }

        @Override // io.b.i
        public void a_(T t) {
            if (this.g) {
                return;
            }
            try {
                io.b.h<? extends U> hVar = (io.b.h) io.b.e.b.b.a(this.f17166b.a(t), "The mapper returned a null ObservableSource");
                if (this.f17168d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        int i = this.r;
                        if (i == this.f17168d) {
                            this.q.offer(hVar);
                            return;
                        }
                        this.r = i + 1;
                    }
                }
                a(hVar);
            } catch (Throwable th) {
                io.b.c.b.b(th);
                this.m.a();
                a(th);
            }
        }

        void a(io.b.h<? extends U> hVar) {
            io.b.h<? extends U> hVarPoll;
            while (hVar instanceof Callable) {
                if (!a((Callable) hVar) || this.f17168d == Integer.MAX_VALUE) {
                    return;
                }
                boolean z = false;
                synchronized (this) {
                    hVarPoll = this.q.poll();
                    if (hVarPoll == null) {
                        this.r--;
                        z = true;
                    }
                }
                if (z) {
                    b();
                    return;
                }
                hVar = hVarPoll;
            }
            long j = this.n;
            this.n = 1 + j;
            a<T, U> aVar = new a<>(this, j);
            if (a(aVar)) {
                hVar.a(aVar);
            }
        }

        boolean a(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.j.get();
                if (aVarArr == l) {
                    aVar.b();
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!this.j.compareAndSet(aVarArr, (a<?, ?>[]) aVarArr2));
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        void b(a<T, U> aVar) {
            a<?, ?>[] aVarArr;
            a<?, ?>[] aVarArr2;
            do {
                aVarArr = this.j.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = -1;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (aVarArr[i2] == aVar) {
                        i = i2;
                        break;
                    }
                    i2++;
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = k;
                } else {
                    a<?, ?>[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!this.j.compareAndSet(aVarArr, aVarArr2));
        }

        boolean a(Callable<? extends U> callable) {
            try {
                U uCall = callable.call();
                if (uCall == null) {
                    return true;
                }
                if (get() == 0 && compareAndSet(0, 1)) {
                    this.f17165a.a_(uCall);
                    if (decrementAndGet() == 0) {
                        return true;
                    }
                } else {
                    io.b.e.c.d<U> aVar = this.f;
                    if (aVar == null) {
                        if (this.f17168d == Integer.MAX_VALUE) {
                            aVar = new io.b.e.f.b<>(this.e);
                        } else {
                            aVar = new io.b.e.f.a<>(this.f17168d);
                        }
                        this.f = aVar;
                    }
                    if (!aVar.a(uCall)) {
                        a(new IllegalStateException("Scalar queue full?!"));
                        return true;
                    }
                    if (getAndIncrement() != 0) {
                        return false;
                    }
                }
                c();
                return true;
            } catch (Throwable th) {
                io.b.c.b.b(th);
                this.h.a(th);
                b();
                return true;
            }
        }

        void a(U u, a<T, U> aVar) {
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f17165a.a_(u);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                io.b.e.c.e bVar = aVar.f17164d;
                if (bVar == null) {
                    bVar = new io.b.e.f.b(this.e);
                    aVar.f17164d = bVar;
                }
                bVar.a(u);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            c();
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.g) {
                io.b.g.a.a(th);
            } else if (this.h.a(th)) {
                this.g = true;
                b();
            } else {
                io.b.g.a.a(th);
            }
        }

        @Override // io.b.i
        public void U_() {
            if (this.g) {
                return;
            }
            this.g = true;
            b();
        }

        @Override // io.b.b.b
        public void a() {
            Throwable thA;
            if (this.i) {
                return;
            }
            this.i = true;
            if (!e() || (thA = this.h.a()) == null || thA == io.b.e.h.d.f17275a) {
                return;
            }
            io.b.g.a.a(thA);
        }

        void b() {
            if (getAndIncrement() == 0) {
                c();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        void c() {
            int size;
            io.b.i<? super U> iVar = this.f17165a;
            int iAddAndGet = 1;
            while (!d()) {
                io.b.e.c.d<U> dVar = this.f;
                if (dVar != null) {
                    while (!d()) {
                        U uB = dVar.b();
                        if (uB != null) {
                            iVar.a_(uB);
                        } else if (uB == null) {
                        }
                    }
                    return;
                }
                boolean z = this.g;
                io.b.e.c.d<U> dVar2 = this.f;
                a<?, ?>[] aVarArr = this.j.get();
                int length = aVarArr.length;
                boolean z2 = false;
                if (this.f17168d != Integer.MAX_VALUE) {
                    synchronized (this) {
                        size = this.q.size();
                    }
                } else {
                    size = 0;
                }
                if (z && ((dVar2 == null || dVar2.c()) && length == 0 && size == 0)) {
                    Throwable thA = this.h.a();
                    if (thA != io.b.e.h.d.f17275a) {
                        if (thA == null) {
                            iVar.U_();
                            return;
                        } else {
                            iVar.a(thA);
                            return;
                        }
                    }
                    return;
                }
                if (length != 0) {
                    long j = this.o;
                    int i = this.p;
                    if (length <= i || aVarArr[i].f17161a != j) {
                        if (length <= i) {
                            i = 0;
                        }
                        for (int i2 = 0; i2 < length && aVarArr[i].f17161a != j; i2++) {
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                        }
                        this.p = i;
                        this.o = aVarArr[i].f17161a;
                    }
                    int i3 = 0;
                    boolean z3 = false;
                    while (i3 < length) {
                        if (d()) {
                            return;
                        }
                        a<T, U> aVar = aVarArr[i];
                        while (!d()) {
                            io.b.e.c.e<U> eVar = aVar.f17164d;
                            if (eVar != null) {
                                do {
                                    try {
                                        U uB2 = eVar.b();
                                        if (uB2 != null) {
                                            iVar.a_(uB2);
                                        } else if (uB2 == null) {
                                        }
                                    } catch (Throwable th) {
                                        io.b.c.b.b(th);
                                        aVar.b();
                                        this.h.a(th);
                                        if (d()) {
                                            return;
                                        }
                                        b(aVar);
                                        i3++;
                                        z3 = true;
                                    }
                                } while (!d());
                                return;
                            }
                            boolean z4 = aVar.f17163c;
                            io.b.e.c.e<U> eVar2 = aVar.f17164d;
                            if (z4 && (eVar2 == null || eVar2.c())) {
                                b(aVar);
                                if (d()) {
                                    return;
                                } else {
                                    z3 = true;
                                }
                            }
                            i++;
                            if (i == length) {
                                i = 0;
                            }
                            i3++;
                        }
                        return;
                    }
                    this.p = i;
                    this.o = aVarArr[i].f17161a;
                    z2 = z3;
                }
                if (z2) {
                    if (this.f17168d != Integer.MAX_VALUE) {
                        synchronized (this) {
                            io.b.h<? extends U> hVarPoll = this.q.poll();
                            if (hVarPoll == null) {
                                this.r--;
                            } else {
                                a(hVarPoll);
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        boolean d() {
            if (this.i) {
                return true;
            }
            Throwable th = this.h.get();
            if (this.f17167c || th == null) {
                return false;
            }
            e();
            Throwable thA = this.h.a();
            if (thA != io.b.e.h.d.f17275a) {
                this.f17165a.a(thA);
            }
            return true;
        }

        boolean e() {
            a<?, ?>[] andSet;
            this.m.a();
            a<?, ?>[] aVarArr = this.j.get();
            a<?, ?>[] aVarArr2 = l;
            if (aVarArr == aVarArr2 || (andSet = this.j.getAndSet(aVarArr2)) == aVarArr2) {
                return false;
            }
            for (a<?, ?> aVar : andSet) {
                aVar.b();
            }
            return true;
        }
    }

    static final class a<T, U> extends AtomicReference<io.b.b.b> implements io.b.i<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final long f17161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T, U> f17162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile boolean f17163c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile io.b.e.c.e<U> f17164d;
        int e;

        a(b<T, U> bVar, long j) {
            this.f17161a = j;
            this.f17162b = bVar;
        }

        @Override // io.b.i
        public void a(io.b.b.b bVar) {
            if (io.b.e.a.b.b(this, bVar) && (bVar instanceof io.b.e.c.a)) {
                io.b.e.c.a aVar = (io.b.e.c.a) bVar;
                int iA = aVar.a(7);
                if (iA == 1) {
                    this.e = iA;
                    this.f17164d = aVar;
                    this.f17163c = true;
                    this.f17162b.b();
                    return;
                }
                if (iA == 2) {
                    this.e = iA;
                    this.f17164d = aVar;
                }
            }
        }

        @Override // io.b.i
        public void a_(U u) {
            if (this.e == 0) {
                this.f17162b.a(u, this);
            } else {
                this.f17162b.b();
            }
        }

        @Override // io.b.i
        public void a(Throwable th) {
            if (this.f17162b.h.a(th)) {
                if (!this.f17162b.f17167c) {
                    this.f17162b.e();
                }
                this.f17163c = true;
                this.f17162b.b();
                return;
            }
            io.b.g.a.a(th);
        }

        @Override // io.b.i
        public void U_() {
            this.f17163c = true;
            this.f17162b.b();
        }

        public void b() {
            io.b.e.a.b.a(this);
        }
    }
}
