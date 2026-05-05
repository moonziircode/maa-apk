package io.b.e.b;

import java.util.Comparator;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final io.b.d.e<Object, Object> f17116a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f17117b = new d();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final io.b.d.a f17118c = new C0259a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final io.b.d.d<Object> f17119d = new b();
    public static final io.b.d.d<Throwable> e = new e();
    public static final io.b.d.d<Throwable> f = new k();
    public static final io.b.d.f g = new c();
    static final io.b.d.g<Object> h = new l();
    static final io.b.d.g<Object> i = new f();
    static final Callable<Object> j = new j();
    static final Comparator<Object> k = new i();
    public static final io.b.d.d<org.a.a> l = new h();

    public static <T> io.b.d.e<T, T> a() {
        return (io.b.d.e<T, T>) f17116a;
    }

    public static <T> io.b.d.d<T> b() {
        return (io.b.d.d<T>) f17119d;
    }

    static final class g implements io.b.d.e<Object, Object> {
        @Override // io.b.d.e
        public Object a(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }

        g() {
        }
    }

    static final class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }

        d() {
        }
    }

    /* JADX INFO: renamed from: io.b.e.b.a$a, reason: collision with other inner class name */
    static final class C0259a implements io.b.d.a {
        @Override // io.b.d.a
        public void a() {
        }

        public String toString() {
            return "EmptyAction";
        }

        C0259a() {
        }
    }

    static final class b implements io.b.d.d<Object> {
        @Override // io.b.d.d
        public void a(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }

        b() {
        }
    }

    static final class e implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public void a(Throwable th) {
            io.b.g.a.a(th);
        }
    }

    static final class k implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public void a(Throwable th) {
            io.b.g.a.a(new io.b.c.d(th));
        }
    }

    static final class c implements io.b.d.f {
        c() {
        }
    }

    static final class l implements io.b.d.g<Object> {
        l() {
        }
    }

    static final class f implements io.b.d.g<Object> {
        f() {
        }
    }

    static final class j implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }

        j() {
        }
    }

    static final class i implements Comparator<Object> {
        i() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    static final class h implements io.b.d.d<org.a.a> {
        h() {
        }

        @Override // io.b.d.d
        public void a(org.a.a aVar) throws Exception {
            aVar.a(Long.MAX_VALUE);
        }
    }
}
