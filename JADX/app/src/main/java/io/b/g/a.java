package io.b.g;

import io.b.b;
import io.b.c;
import io.b.d.d;
import io.b.d.e;
import io.b.f;
import io.b.g;
import io.b.i;
import io.b.j;
import io.b.k;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile d<? super Throwable> f17289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static volatile e<? super Runnable, ? extends Runnable> f17290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static volatile e<? super Callable<j>, ? extends j> f17291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static volatile e<? super Callable<j>, ? extends j> f17292d;
    static volatile e<? super Callable<j>, ? extends j> e;
    static volatile e<? super Callable<j>, ? extends j> f;
    static volatile e<? super j, ? extends j> g;
    static volatile e<? super io.b.e, ? extends io.b.e> h;
    static volatile e<? super g, ? extends g> i;
    static volatile e<? super f, ? extends f> j;
    static volatile e<? super k, ? extends k> k;
    static volatile e<? super b, ? extends b> l;
    static volatile io.b.d.b<? super g, ? super i, ? extends i> m;
    static volatile io.b.d.b<? super b, ? super c, ? extends c> n;

    public static j a(Callable<j> callable) {
        io.b.e.b.b.a(callable, "Scheduler Callable can't be null");
        e<? super Callable<j>, ? extends j> eVar = f17291c;
        if (eVar == null) {
            return e(callable);
        }
        return a(eVar, callable);
    }

    public static j b(Callable<j> callable) {
        io.b.e.b.b.a(callable, "Scheduler Callable can't be null");
        e<? super Callable<j>, ? extends j> eVar = e;
        if (eVar == null) {
            return e(callable);
        }
        return a(eVar, callable);
    }

    public static j c(Callable<j> callable) {
        io.b.e.b.b.a(callable, "Scheduler Callable can't be null");
        e<? super Callable<j>, ? extends j> eVar = f;
        if (eVar == null) {
            return e(callable);
        }
        return a(eVar, callable);
    }

    public static j d(Callable<j> callable) {
        io.b.e.b.b.a(callable, "Scheduler Callable can't be null");
        e<? super Callable<j>, ? extends j> eVar = f17292d;
        if (eVar == null) {
            return e(callable);
        }
        return a(eVar, callable);
    }

    public static void a(Throwable th) {
        d<? super Throwable> dVar = f17289a;
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        } else if (!b(th)) {
            th = new io.b.c.f(th);
        }
        if (dVar != null) {
            try {
                dVar.a(th);
                return;
            } catch (Throwable th2) {
                th2.printStackTrace();
                c(th2);
            }
        }
        th.printStackTrace();
        c(th);
    }

    static boolean b(Throwable th) {
        return (th instanceof io.b.c.d) || (th instanceof io.b.c.c) || (th instanceof IllegalStateException) || (th instanceof NullPointerException) || (th instanceof IllegalArgumentException) || (th instanceof io.b.c.a);
    }

    static void c(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public static j a(j jVar) {
        e<? super j, ? extends j> eVar = g;
        return eVar == null ? jVar : (j) a((e<j, R>) eVar, jVar);
    }

    public static Runnable a(Runnable runnable) {
        io.b.e.b.b.a(runnable, "run is null");
        e<? super Runnable, ? extends Runnable> eVar = f17290b;
        return eVar == null ? runnable : (Runnable) a((e<Runnable, R>) eVar, runnable);
    }

    public static <T> i<? super T> a(g<T> gVar, i<? super T> iVar) {
        io.b.d.b<? super g, ? super i, ? extends i> bVar = m;
        return bVar != null ? (i) a(bVar, gVar, iVar) : iVar;
    }

    public static c a(b bVar, c cVar) {
        io.b.d.b<? super b, ? super c, ? extends c> bVar2 = n;
        return bVar2 != null ? (c) a(bVar2, bVar, cVar) : cVar;
    }

    public static <T> f<T> a(f<T> fVar) {
        e<? super f, ? extends f> eVar = j;
        return eVar != null ? (f) a((e<f<T>, R>) eVar, fVar) : fVar;
    }

    public static <T> io.b.e<T> a(io.b.e<T> eVar) {
        e<? super io.b.e, ? extends io.b.e> eVar2 = h;
        return eVar2 != null ? (io.b.e) a((e<io.b.e<T>, R>) eVar2, eVar) : eVar;
    }

    public static <T> g<T> a(g<T> gVar) {
        e<? super g, ? extends g> eVar = i;
        return eVar != null ? (g) a((e<g<T>, R>) eVar, gVar) : gVar;
    }

    public static <T> k<T> a(k<T> kVar) {
        e<? super k, ? extends k> eVar = k;
        return eVar != null ? (k) a((e<k<T>, R>) eVar, kVar) : kVar;
    }

    public static b a(b bVar) {
        e<? super b, ? extends b> eVar = l;
        return eVar != null ? (b) a((e<b, R>) eVar, bVar) : bVar;
    }

    static <T, R> R a(e<T, R> eVar, T t) {
        try {
            return eVar.a(t);
        } catch (Throwable th) {
            throw io.b.e.h.d.a(th);
        }
    }

    static <T, U, R> R a(io.b.d.b<T, U, R> bVar, T t, U u) {
        try {
            return bVar.a(t, u);
        } catch (Throwable th) {
            throw io.b.e.h.d.a(th);
        }
    }

    static j e(Callable<j> callable) {
        try {
            return (j) io.b.e.b.b.a(callable.call(), "Scheduler Callable result can't be null");
        } catch (Throwable th) {
            throw io.b.e.h.d.a(th);
        }
    }

    static j a(e<? super Callable<j>, ? extends j> eVar, Callable<j> callable) {
        return (j) io.b.e.b.b.a(a((e<Callable<j>, R>) eVar, callable), "Scheduler Callable result can't be null");
    }
}
