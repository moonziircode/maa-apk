package androidx.camera.a.a.a.a;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledExecutorService f865a;

    private f() {
    }

    static ScheduledExecutorService a() {
        if (f865a != null) {
            return f865a;
        }
        synchronized (f.class) {
            if (f865a == null) {
                f865a = new c(new Handler(Looper.getMainLooper()));
            }
        }
        return f865a;
    }
}
