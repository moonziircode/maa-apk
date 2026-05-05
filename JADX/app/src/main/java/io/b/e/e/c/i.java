package io.b.e.e.c;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static <T, R> boolean a(io.b.h<T> hVar, io.b.i<? super R> iVar, io.b.d.e<? super T, ? extends io.b.h<? extends R>> eVar) {
        if (!(hVar instanceof Callable)) {
            return false;
        }
        try {
            a.a.a aVar = (Object) ((Callable) hVar).call();
            if (aVar == null) {
                io.b.e.a.c.a((io.b.i<?>) iVar);
                return true;
            }
            try {
                io.b.h hVar2 = (io.b.h) io.b.e.b.b.a(eVar.a(aVar), "The mapper returned a null ObservableSource");
                if (hVar2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) hVar2).call();
                        if (objCall == null) {
                            io.b.e.a.c.a((io.b.i<?>) iVar);
                            return true;
                        }
                        a aVar2 = new a(iVar, objCall);
                        iVar.a(aVar2);
                        aVar2.run();
                    } catch (Throwable th) {
                        io.b.c.b.b(th);
                        io.b.e.a.c.a(th, iVar);
                        return true;
                    }
                } else {
                    hVar2.a(iVar);
                }
                return true;
            } catch (Throwable th2) {
                io.b.c.b.b(th2);
                io.b.e.a.c.a(th2, iVar);
                return true;
            }
        } catch (Throwable th3) {
            io.b.c.b.b(th3);
            io.b.e.a.c.a(th3, iVar);
            return true;
        }
    }

    public static <T, U> io.b.g<U> a(T t, io.b.d.e<? super T, ? extends io.b.h<? extends U>> eVar) {
        return io.b.g.a.a(new b(t, eVar));
    }

    static final class b<T, R> extends io.b.g<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f17186a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.b.d.e<? super T, ? extends io.b.h<? extends R>> f17187b;

        b(T t, io.b.d.e<? super T, ? extends io.b.h<? extends R>> eVar) {
            this.f17186a = t;
            this.f17187b = eVar;
        }

        @Override // io.b.g
        public void b(io.b.i<? super R> iVar) {
            try {
                io.b.h hVar = (io.b.h) io.b.e.b.b.a(this.f17187b.a(this.f17186a), "The mapper returned a null ObservableSource");
                if (hVar instanceof Callable) {
                    try {
                        Object objCall = ((Callable) hVar).call();
                        if (objCall == null) {
                            io.b.e.a.c.a((io.b.i<?>) iVar);
                            return;
                        }
                        a aVar = new a(iVar, objCall);
                        iVar.a(aVar);
                        aVar.run();
                        return;
                    } catch (Throwable th) {
                        io.b.c.b.b(th);
                        io.b.e.a.c.a(th, iVar);
                        return;
                    }
                }
                hVar.a(iVar);
            } catch (Throwable th2) {
                io.b.e.a.c.a(th2, iVar);
            }
        }
    }

    public static final class a<T> extends AtomicInteger implements io.b.e.c.a<T>, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.b.i<? super T> f17184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final T f17185b;

        public a(io.b.i<? super T> iVar, T t) {
            this.f17184a = iVar;
            this.f17185b = t;
        }

        @Override // io.b.e.c.e
        public boolean a(T t) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // io.b.e.c.e
        public T b() throws Exception {
            if (get() != 1) {
                return null;
            }
            lazySet(3);
            return this.f17185b;
        }

        @Override // io.b.e.c.e
        public boolean c() {
            return get() != 1;
        }

        @Override // io.b.e.c.e
        public void d() {
            lazySet(3);
        }

        @Override // io.b.b.b
        public void a() {
            set(3);
        }

        @Override // io.b.e.c.b
        public int a(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            lazySet(1);
            return 1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                this.f17184a.a_(this.f17185b);
                if (get() == 2) {
                    lazySet(3);
                    this.f17184a.U_();
                }
            }
        }
    }
}
