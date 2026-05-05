package rx.schedulers;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import rx.c.c.d;
import rx.c.c.j;
import rx.c.c.l;
import rx.e.c;
import rx.e.f;
import rx.g;

/* JADX INFO: loaded from: classes2.dex */
public final class Schedulers {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicReference<Schedulers> f18482d = new AtomicReference<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f18483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f18484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f18485c;

    private static Schedulers c() {
        while (true) {
            AtomicReference<Schedulers> atomicReference = f18482d;
            Schedulers schedulers = atomicReference.get();
            if (schedulers != null) {
                return schedulers;
            }
            Schedulers schedulers2 = new Schedulers();
            if (atomicReference.compareAndSet(null, schedulers2)) {
                return schedulers2;
            }
            schedulers2.b();
        }
    }

    private Schedulers() {
        rx.e.g gVarF = f.a().f();
        g gVarD = gVarF.d();
        if (gVarD != null) {
            this.f18483a = gVarD;
        } else {
            this.f18483a = rx.e.g.a();
        }
        g gVarE = gVarF.e();
        if (gVarE != null) {
            this.f18484b = gVarE;
        } else {
            this.f18484b = rx.e.g.b();
        }
        g gVarF2 = gVarF.f();
        if (gVarF2 != null) {
            this.f18485c = gVarF2;
        } else {
            this.f18485c = rx.e.g.c();
        }
    }

    public static g immediate() {
        return rx.c.c.f.f18401a;
    }

    public static g trampoline() {
        return l.f18425a;
    }

    public static g newThread() {
        return c.c(c().f18485c);
    }

    public static g computation() {
        return c.a(c().f18483a);
    }

    public static g io() {
        return c.b(c().f18484b);
    }

    public static TestScheduler test() {
        return new TestScheduler();
    }

    public static g from(Executor executor) {
        return new rx.c.c.c(executor);
    }

    public static void reset() {
        Schedulers andSet = f18482d.getAndSet(null);
        if (andSet != null) {
            andSet.b();
        }
    }

    public static void start() {
        Schedulers schedulersC = c();
        schedulersC.a();
        synchronized (schedulersC) {
            d.f18395a.a();
        }
    }

    public static void shutdown() {
        Schedulers schedulersC = c();
        schedulersC.b();
        synchronized (schedulersC) {
            d.f18395a.b();
        }
    }

    synchronized void a() {
        Object obj = this.f18483a;
        if (obj instanceof j) {
            ((j) obj).a();
        }
        Object obj2 = this.f18484b;
        if (obj2 instanceof j) {
            ((j) obj2).a();
        }
        Object obj3 = this.f18485c;
        if (obj3 instanceof j) {
            ((j) obj3).a();
        }
    }

    synchronized void b() {
        Object obj = this.f18483a;
        if (obj instanceof j) {
            ((j) obj).b();
        }
        Object obj2 = this.f18484b;
        if (obj2 instanceof j) {
            ((j) obj2).b();
        }
        Object obj3 = this.f18485c;
        if (obj3 instanceof j) {
            ((j) obj3).b();
        }
    }
}
