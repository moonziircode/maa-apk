package io.b.h;

import io.b.e.g.k;
import io.b.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final j f17293a = io.b.g.a.d(new h());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final j f17294b = io.b.g.a.a(new b());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final j f17295c = io.b.g.a.b(new c());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final j f17296d = k.c();
    static final j e = io.b.g.a.c(new f());

    /* JADX INFO: renamed from: io.b.h.a$a, reason: collision with other inner class name */
    static final class C0265a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f17297a = new io.b.e.g.b();
    }

    static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f17298a = new io.b.e.g.c();
    }

    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f17299a = new io.b.e.g.d();
    }

    static final class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f17300a = new io.b.e.g.j();
    }

    public static j a() {
        return io.b.g.a.a(f17295c);
    }

    static final class c implements Callable<j> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j call() throws Exception {
            return d.f17298a;
        }
    }

    static final class f implements Callable<j> {
        f() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j call() throws Exception {
            return e.f17299a;
        }
    }

    static final class h implements Callable<j> {
        h() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j call() throws Exception {
            return g.f17300a;
        }
    }

    static final class b implements Callable<j> {
        b() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j call() throws Exception {
            return C0265a.f17297a;
        }
    }
}
