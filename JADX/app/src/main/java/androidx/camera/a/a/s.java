package androidx.camera.a.a;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public abstract Executor a();

    public abstract Handler b();

    public static s a(Executor executor, Handler handler) {
        return new a(executor, handler);
    }
}
