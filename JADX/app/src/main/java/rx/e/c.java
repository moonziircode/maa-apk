package rx.e;

import java.util.concurrent.ScheduledExecutorService;
import rx.Single;
import rx.b;
import rx.d;
import rx.j;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile rx.b.b<Throwable> f18449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile rx.b.d<d.a, d.a> f18450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile rx.b.d<Single.a, Single.a> f18451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile rx.b.d<b.a, b.a> f18452d;
    static volatile rx.b.e<rx.d, d.a, d.a> e;
    static volatile rx.b.e<Single, Single.a, Single.a> f;
    static volatile rx.b.e<rx.b, b.a, b.a> g;
    static volatile rx.b.d<rx.g, rx.g> h;
    static volatile rx.b.d<rx.g, rx.g> i;
    static volatile rx.b.d<rx.g, rx.g> j;
    static volatile rx.b.d<rx.b.a, rx.b.a> k;
    static volatile rx.b.d<j, j> l;
    static volatile rx.b.d<j, j> m;
    static volatile rx.b.c<? extends ScheduledExecutorService> n;
    static volatile rx.b.d<Throwable, Throwable> o;
    static volatile rx.b.d<Throwable, Throwable> p;
    static volatile rx.b.d<Throwable, Throwable> q;
    static volatile rx.b.d<d.b, d.b> r;
    static volatile rx.b.d<d.b, d.b> s;
    static volatile rx.b.d<b.InterfaceC0284b, b.InterfaceC0284b> t;

    static {
        a();
    }

    static void a() {
        f18449a = new rx.b.b<Throwable>() { // from class: rx.e.c.1
            @Override // rx.b.b
            public void a(Throwable th) {
                f.a().b().a(th);
            }
        };
        e = new rx.b.e<rx.d, d.a, d.a>() { // from class: rx.e.c.9
            @Override // rx.b.e
            public d.a a(rx.d dVar, d.a aVar) {
                return f.a().c().a(dVar, aVar);
            }
        };
        l = new rx.b.d<j, j>() { // from class: rx.e.c.10
            @Override // rx.b.d
            public j a(j jVar) {
                return f.a().c().a(jVar);
            }
        };
        f = new rx.b.e<Single, Single.a, Single.a>() { // from class: rx.e.c.11
            @Override // rx.b.e
            public Single.a a(Single single, Single.a aVar) {
                h hVarD = f.a().d();
                return hVarD == i.a() ? aVar : new rx.c.a.g(hVarD.a(single, new rx.c.a.i(aVar)));
            }
        };
        m = new rx.b.d<j, j>() { // from class: rx.e.c.12
            @Override // rx.b.d
            public j a(j jVar) {
                return f.a().d().a(jVar);
            }
        };
        g = new rx.b.e<rx.b, b.a, b.a>() { // from class: rx.e.c.13
            @Override // rx.b.e
            public b.a a(rx.b bVar, b.a aVar) {
                return f.a().e().a(bVar, aVar);
            }
        };
        k = new rx.b.d<rx.b.a, rx.b.a>() { // from class: rx.e.c.14
            @Override // rx.b.d
            public rx.b.a a(rx.b.a aVar) {
                return f.a().f().a(aVar);
            }
        };
        o = new rx.b.d<Throwable, Throwable>() { // from class: rx.e.c.15
            @Override // rx.b.d
            public Throwable a(Throwable th) {
                return f.a().c().a(th);
            }
        };
        r = new rx.b.d<d.b, d.b>() { // from class: rx.e.c.16
            @Override // rx.b.d
            public d.b a(d.b bVar) {
                return f.a().c().a(bVar);
            }
        };
        p = new rx.b.d<Throwable, Throwable>() { // from class: rx.e.c.2
            @Override // rx.b.d
            public Throwable a(Throwable th) {
                return f.a().d().a(th);
            }
        };
        s = new rx.b.d<d.b, d.b>() { // from class: rx.e.c.3
            @Override // rx.b.d
            public d.b a(d.b bVar) {
                return f.a().d().a(bVar);
            }
        };
        q = new rx.b.d<Throwable, Throwable>() { // from class: rx.e.c.4
            @Override // rx.b.d
            public Throwable a(Throwable th) {
                return f.a().e().a(th);
            }
        };
        t = new rx.b.d<b.InterfaceC0284b, b.InterfaceC0284b>() { // from class: rx.e.c.5
            @Override // rx.b.d
            public b.InterfaceC0284b a(b.InterfaceC0284b interfaceC0284b) {
                return f.a().e().a(interfaceC0284b);
            }
        };
        b();
    }

    static void b() {
        f18450b = new rx.b.d<d.a, d.a>() { // from class: rx.e.c.6
            @Override // rx.b.d
            public d.a a(d.a aVar) {
                return f.a().c().a(aVar);
            }
        };
        f18451c = new rx.b.d<Single.a, Single.a>() { // from class: rx.e.c.7
            @Override // rx.b.d
            public Single.a a(Single.a aVar) {
                return f.a().d().a(aVar);
            }
        };
        f18452d = new rx.b.d<b.a, b.a>() { // from class: rx.e.c.8
            @Override // rx.b.d
            public b.a a(b.a aVar) {
                return f.a().e().a(aVar);
            }
        };
    }

    public static void a(Throwable th) {
        rx.b.b<Throwable> bVar = f18449a;
        if (bVar != null) {
            try {
                bVar.a(th);
                return;
            } catch (Throwable th2) {
                System.err.println("The onError handler threw an Exception. It shouldn't. => " + th2.getMessage());
                th2.printStackTrace();
                b(th2);
            }
        }
        b(th);
    }

    static void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static <T> d.a<T> a(d.a<T> aVar) {
        rx.b.d<d.a, d.a> dVar = f18450b;
        return dVar != null ? dVar.a(aVar) : aVar;
    }

    public static b.a a(b.a aVar) {
        rx.b.d<b.a, b.a> dVar = f18452d;
        return dVar != null ? dVar.a(aVar) : aVar;
    }

    public static rx.g a(rx.g gVar) {
        rx.b.d<rx.g, rx.g> dVar = h;
        return dVar != null ? dVar.a(gVar) : gVar;
    }

    public static rx.g b(rx.g gVar) {
        rx.b.d<rx.g, rx.g> dVar = i;
        return dVar != null ? dVar.a(gVar) : gVar;
    }

    public static rx.g c(rx.g gVar) {
        rx.b.d<rx.g, rx.g> dVar = j;
        return dVar != null ? dVar.a(gVar) : gVar;
    }

    public static rx.b.a a(rx.b.a aVar) {
        rx.b.d<rx.b.a, rx.b.a> dVar = k;
        return dVar != null ? dVar.a(aVar) : aVar;
    }

    public static <T> d.a<T> a(rx.d<T> dVar, d.a<T> aVar) {
        rx.b.e<rx.d, d.a, d.a> eVar = e;
        return eVar != null ? eVar.a(dVar, aVar) : aVar;
    }

    public static j a(j jVar) {
        rx.b.d<j, j> dVar = l;
        return dVar != null ? dVar.a(jVar) : jVar;
    }

    public static Throwable c(Throwable th) {
        rx.b.d<Throwable, Throwable> dVar = o;
        return dVar != null ? dVar.a(th) : th;
    }

    public static <T, R> d.b<R, T> a(d.b<R, T> bVar) {
        rx.b.d<d.b, d.b> dVar = r;
        return dVar != null ? dVar.a(bVar) : bVar;
    }

    public static <T, R> d.b<R, T> b(d.b<R, T> bVar) {
        rx.b.d<d.b, d.b> dVar = s;
        return dVar != null ? dVar.a(bVar) : bVar;
    }

    public static <T> b.a a(rx.b bVar, b.a aVar) {
        rx.b.e<rx.b, b.a, b.a> eVar = g;
        return eVar != null ? eVar.a(bVar, aVar) : aVar;
    }

    public static Throwable d(Throwable th) {
        rx.b.d<Throwable, Throwable> dVar = q;
        return dVar != null ? dVar.a(th) : th;
    }

    public static rx.b.c<? extends ScheduledExecutorService> c() {
        return n;
    }
}
