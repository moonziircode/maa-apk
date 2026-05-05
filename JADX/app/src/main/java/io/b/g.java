package io.b;

import com.google.crypto.tink.shaded.protobuf.Reader;
import io.b.e.e.c.l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g<T> implements h<T> {
    protected abstract void b(i<? super T> iVar);

    public static int a() {
        return e.a();
    }

    public static <T> g<T> a(Iterable<? extends h<? extends T>> iterable) {
        io.b.e.b.b.a(iterable, "sources is null");
        return b(iterable).a(io.b.e.b.a.a(), a(), false);
    }

    public static <T> g<T> b() {
        return io.b.g.a.a(io.b.e.e.c.d.f17157a);
    }

    public static <T> g<T> b(Iterable<? extends T> iterable) {
        io.b.e.b.b.a(iterable, "source is null");
        return io.b.g.a.a(new io.b.e.e.c.f(iterable));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> g<R> a(io.b.d.e<? super T, ? extends h<? extends R>> eVar, int i, boolean z) {
        io.b.e.b.b.a(eVar, "mapper is null");
        io.b.e.b.b.a(i, "prefetch");
        if (this instanceof io.b.e.c.c) {
            Object objCall = ((io.b.e.c.c) this).call();
            if (objCall == null) {
                return b();
            }
            return io.b.e.e.c.i.a(objCall, eVar);
        }
        return io.b.g.a.a(new io.b.e.e.c.b(this, eVar, i, z ? io.b.e.h.c.END : io.b.e.h.c.BOUNDARY));
    }

    private g<T> a(io.b.d.d<? super T> dVar, io.b.d.d<? super Throwable> dVar2, io.b.d.a aVar, io.b.d.a aVar2) {
        io.b.e.b.b.a(dVar, "onNext is null");
        io.b.e.b.b.a(dVar2, "onError is null");
        io.b.e.b.b.a(aVar, "onComplete is null");
        io.b.e.b.b.a(aVar2, "onAfterTerminate is null");
        return io.b.g.a.a(new io.b.e.e.c.c(this, dVar, dVar2, aVar, aVar2));
    }

    public final g<T> a(io.b.d.d<? super Throwable> dVar) {
        return a(io.b.e.b.a.b(), dVar, io.b.e.b.a.f17118c, io.b.e.b.a.f17118c);
    }

    public final g<T> b(io.b.d.d<? super T> dVar) {
        return a(dVar, io.b.e.b.a.b(), io.b.e.b.a.f17118c, io.b.e.b.a.f17118c);
    }

    public final <R> g<R> a(io.b.d.e<? super T, ? extends h<? extends R>> eVar) {
        return a((io.b.d.e) eVar, false);
    }

    public final <R> g<R> a(io.b.d.e<? super T, ? extends h<? extends R>> eVar, boolean z) {
        return a(eVar, z, Reader.READ_DONE);
    }

    public final <R> g<R> a(io.b.d.e<? super T, ? extends h<? extends R>> eVar, boolean z, int i) {
        return a(eVar, z, i, a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> g<R> a(io.b.d.e<? super T, ? extends h<? extends R>> eVar, boolean z, int i, int i2) {
        io.b.e.b.b.a(eVar, "mapper is null");
        io.b.e.b.b.a(i, "maxConcurrency");
        io.b.e.b.b.a(i2, "bufferSize");
        if (this instanceof io.b.e.c.c) {
            Object objCall = ((io.b.e.c.c) this).call();
            if (objCall == null) {
                return b();
            }
            return io.b.e.e.c.i.a(objCall, eVar);
        }
        return io.b.g.a.a(new io.b.e.e.c.e(this, eVar, z, i, i2));
    }

    public final b c() {
        return io.b.g.a.a(new io.b.e.e.c.g(this));
    }

    public final g<T> a(j jVar) {
        return a(jVar, false, a());
    }

    public final g<T> a(j jVar, boolean z, int i) {
        io.b.e.b.b.a(jVar, "scheduler is null");
        io.b.e.b.b.a(i, "bufferSize");
        return io.b.g.a.a(new io.b.e.e.c.h(this, jVar, z, i));
    }

    public final f<T> d() {
        return io.b.g.a.a(new io.b.e.e.c.j(this));
    }

    public final k<T> e() {
        return io.b.g.a.a(new io.b.e.e.c.k(this, null));
    }

    public final io.b.b.b a(io.b.d.d<? super T> dVar, io.b.d.d<? super Throwable> dVar2) {
        return a(dVar, dVar2, io.b.e.b.a.f17118c, io.b.e.b.a.b());
    }

    public final io.b.b.b a(io.b.d.d<? super T> dVar, io.b.d.d<? super Throwable> dVar2, io.b.d.a aVar, io.b.d.d<? super io.b.b.b> dVar3) {
        io.b.e.b.b.a(dVar, "onNext is null");
        io.b.e.b.b.a(dVar2, "onError is null");
        io.b.e.b.b.a(aVar, "onComplete is null");
        io.b.e.b.b.a(dVar3, "onSubscribe is null");
        io.b.e.d.c cVar = new io.b.e.d.c(dVar, dVar2, aVar, dVar3);
        a(cVar);
        return cVar;
    }

    @Override // io.b.h
    public final void a(i<? super T> iVar) {
        io.b.e.b.b.a(iVar, "observer is null");
        try {
            i<? super T> iVarA = io.b.g.a.a(this, iVar);
            io.b.e.b.b.a(iVarA, "Plugin returned null Observer");
            b(iVarA);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            io.b.c.b.b(th);
            io.b.g.a.a(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final g<T> b(j jVar) {
        io.b.e.b.b.a(jVar, "scheduler is null");
        return io.b.g.a.a(new l(this, jVar));
    }

    public final e<T> a(a aVar) {
        io.b.e.e.a.b bVar = new io.b.e.e.a.b(this);
        int i = AnonymousClass1.f17288a[aVar.ordinal()];
        if (i == 1) {
            return bVar.c();
        }
        if (i == 2) {
            return bVar.d();
        }
        if (i == 3) {
            return bVar;
        }
        if (i == 4) {
            return io.b.g.a.a(new io.b.e.e.a.e(bVar));
        }
        return bVar.b();
    }

    /* JADX INFO: renamed from: io.b.g$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f17288a;

        static {
            int[] iArr = new int[a.values().length];
            f17288a = iArr;
            try {
                iArr[a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17288a[a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17288a[a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17288a[a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
