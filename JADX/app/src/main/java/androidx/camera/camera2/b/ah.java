package androidx.camera.camera2.b;

import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.camera2.b.ae;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class ah {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1487a;

    interface b {
        androidx.camera.camera2.b.a.a.g a(int i, List<androidx.camera.camera2.b.a.a.b> list, ae.a aVar);

        com.google.a.a.a.a<Void> a(CameraDevice cameraDevice, androidx.camera.camera2.b.a.a.g gVar);

        com.google.a.a.a.a<List<Surface>> a(List<androidx.camera.a.a.z> list, long j);

        Executor h();

        boolean i();
    }

    ah(b bVar) {
        this.f1487a = bVar;
    }

    com.google.a.a.a.a<Void> a(CameraDevice cameraDevice, androidx.camera.camera2.b.a.a.g gVar) {
        return this.f1487a.a(cameraDevice, gVar);
    }

    androidx.camera.camera2.b.a.a.g a(int i, List<androidx.camera.camera2.b.a.a.b> list, ae.a aVar) {
        return this.f1487a.a(i, list, aVar);
    }

    com.google.a.a.a.a<List<Surface>> a(List<androidx.camera.a.a.z> list, long j) {
        return this.f1487a.a(list, j);
    }

    boolean a() {
        return this.f1487a.i();
    }

    public Executor b() {
        return this.f1487a.h();
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f1488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ScheduledExecutorService f1489b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Handler f1490c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final w f1491d;
        private final int e;
        private final Set<String> f;

        a(Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler, w wVar, int i) {
            HashSet hashSet = new HashSet();
            this.f = hashSet;
            this.f1488a = executor;
            this.f1489b = scheduledExecutorService;
            this.f1490c = handler;
            this.f1491d = wVar;
            this.e = i;
            if (Build.VERSION.SDK_INT < 23) {
                hashSet.add("force_close");
            }
            if (i == 2 || Build.VERSION.SDK_INT <= 23) {
                hashSet.add("deferrableSurface_close");
            }
            if (i == 2) {
                hashSet.add("wait_for_request");
            }
        }

        ah a() {
            if (this.f.isEmpty()) {
                return new ah(new af(this.f1491d, this.f1488a, this.f1489b, this.f1490c));
            }
            return new ah(new ag(this.f, this.f1491d, this.f1488a, this.f1489b, this.f1490c));
        }
    }
}
