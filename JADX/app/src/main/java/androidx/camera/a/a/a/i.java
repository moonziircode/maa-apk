package androidx.camera.a.a.a;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f941a;

    public static Handler a() {
        if (f941a != null) {
            return f941a;
        }
        synchronized (i.class) {
            if (f941a == null) {
                f941a = androidx.core.c.d.a(Looper.getMainLooper());
            }
        }
        return f941a;
    }

    private i() {
    }
}
