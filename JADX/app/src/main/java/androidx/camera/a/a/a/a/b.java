package androidx.camera.a.a.a.a;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class b implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile b f845a;

    b() {
    }

    static Executor a() {
        if (f845a != null) {
            return f845a;
        }
        synchronized (b.class) {
            if (f845a == null) {
                f845a = new b();
            }
        }
        return f845a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
