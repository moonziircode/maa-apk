package rx.e;

import java.util.Objects;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g f18459a = new g();

    @Deprecated
    public rx.b.a a(rx.b.a aVar) {
        return aVar;
    }

    public rx.g d() {
        return null;
    }

    public rx.g e() {
        return null;
    }

    public rx.g f() {
        return null;
    }

    public static rx.g a() {
        return a(new rx.c.e.c("RxComputationScheduler-"));
    }

    public static rx.g a(ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory == null");
        return new rx.c.c.b(threadFactory);
    }

    public static rx.g b() {
        return b(new rx.c.e.c("RxIoScheduler-"));
    }

    public static rx.g b(ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory == null");
        return new rx.c.c.a(threadFactory);
    }

    public static rx.g c() {
        return c(new rx.c.e.c("RxNewThreadScheduler-"));
    }

    public static rx.g c(ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory == null");
        return new rx.c.c.g(threadFactory);
    }

    public static g g() {
        return f18459a;
    }
}
