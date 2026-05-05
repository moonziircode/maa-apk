package io.b.a.a;

import io.b.c.b;
import io.b.d.e;
import io.b.j;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile e<Callable<j>, j> f17089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile e<j, j> f17090b;

    public static j a(Callable<j> callable) {
        Objects.requireNonNull(callable, "scheduler == null");
        e<Callable<j>, j> eVar = f17089a;
        if (eVar == null) {
            return b(callable);
        }
        return a(eVar, callable);
    }

    public static j a(j jVar) {
        Objects.requireNonNull(jVar, "scheduler == null");
        e<j, j> eVar = f17090b;
        return eVar == null ? jVar : (j) a((e<j, R>) eVar, jVar);
    }

    static j b(Callable<j> callable) {
        try {
            j jVarCall = callable.call();
            if (jVarCall != null) {
                return jVarCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th) {
            throw b.a(th);
        }
    }

    static j a(e<Callable<j>, j> eVar, Callable<j> callable) {
        j jVar = (j) a((e<Callable<j>, R>) eVar, callable);
        Objects.requireNonNull(jVar, "Scheduler Callable returned null");
        return jVar;
    }

    static <T, R> R a(e<T, R> eVar, T t) {
        try {
            return eVar.a(t);
        } catch (Throwable th) {
            throw b.a(th);
        }
    }
}
