package androidx.camera.a.b;

import androidx.camera.a.a.au;
import androidx.camera.a.a.y;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface g extends au {
    public static final y.a<Executor> i = y.a.a("camerax.core.thread.backgroundExecutor", Executor.class);

    Executor a(Executor executor);

    /* JADX INFO: renamed from: androidx.camera.a.b.g$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static Executor $default$a(g _this, Executor executor) {
            return (Executor) _this.a(g.i, executor);
        }
    }
}
