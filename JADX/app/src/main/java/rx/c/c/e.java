package rx.c.c;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
enum e {
    ;


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final rx.c.e.c f18399a = new rx.c.e.c("RxScheduledExecutorPool-");

    static ThreadFactory a() {
        return f18399a;
    }

    public static ScheduledExecutorService b() {
        rx.b.c<? extends ScheduledExecutorService> cVarC = rx.e.c.c();
        if (cVarC == null) {
            return c();
        }
        return cVarC.call();
    }

    static ScheduledExecutorService c() {
        return Executors.newScheduledThreadPool(1, a());
    }
}
