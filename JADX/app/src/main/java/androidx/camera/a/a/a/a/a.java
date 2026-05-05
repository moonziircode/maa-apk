package androidx.camera.a.a.a.a;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static ScheduledExecutorService a() {
        return f.a();
    }

    public static Executor b() {
        return e.a();
    }

    public static Executor c() {
        return b.a();
    }

    public static Executor a(Executor executor) {
        return new g(executor);
    }

    public static ScheduledExecutorService a(Handler handler) {
        return new c(handler);
    }

    public static Executor d() {
        return d.a();
    }
}
