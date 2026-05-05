package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.os.Build;
import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1429a;

    interface a {
        void a(androidx.camera.camera2.b.a.a.g gVar) throws CameraAccessException;
    }

    private f(CameraDevice cameraDevice, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1429a = new i(cameraDevice);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1429a = h.b(cameraDevice, handler);
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.f1429a = g.a(cameraDevice, handler);
        } else {
            this.f1429a = j.c(cameraDevice, handler);
        }
    }

    public static f a(CameraDevice cameraDevice, Handler handler) {
        return new f(cameraDevice, handler);
    }

    public void a(androidx.camera.camera2.b.a.a.g gVar) throws CameraAccessException {
        this.f1429a.a(gVar);
    }

    static final class b extends CameraDevice.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraDevice.StateCallback f1430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1431b;

        b(Executor executor, CameraDevice.StateCallback stateCallback) {
            this.f1431b = executor;
            this.f1430a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(final CameraDevice cameraDevice) {
            this.f1431b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.f.b.1
                @Override // java.lang.Runnable
                public void run() {
                    b.this.f1430a.onOpened(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(final CameraDevice cameraDevice) {
            this.f1431b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.f.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.f1430a.onDisconnected(cameraDevice);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(final CameraDevice cameraDevice, final int i) {
            this.f1431b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.f.b.3
                @Override // java.lang.Runnable
                public void run() {
                    b.this.f1430a.onError(cameraDevice, i);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(final CameraDevice cameraDevice) {
            this.f1431b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.f.b.4
                @Override // java.lang.Runnable
                public void run() {
                    b.this.f1430a.onClosed(cameraDevice);
                }
            });
        }
    }
}
