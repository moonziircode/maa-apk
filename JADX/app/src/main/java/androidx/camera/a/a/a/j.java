package androidx.camera.a.a.a;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void b() {
        androidx.core.f.f.a(a(), "Not in application's main thread");
    }
}
