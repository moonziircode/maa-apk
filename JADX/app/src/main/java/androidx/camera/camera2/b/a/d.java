package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.b.a.b;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class d implements b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraCaptureSession f1424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1425b;

    d(CameraCaptureSession cameraCaptureSession, Object obj) {
        this.f1424a = (CameraCaptureSession) androidx.core.f.f.a(cameraCaptureSession);
        this.f1425b = obj;
    }

    static b.a a(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new d(cameraCaptureSession, new a(handler));
    }

    @Override // androidx.camera.camera2.b.a.b.a
    public int a(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1424a.captureBurst(list, new b.C0030b(executor, captureCallback), ((a) this.f1425b).f1426a);
    }

    @Override // androidx.camera.camera2.b.a.b.a
    public int a(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1424a.setRepeatingRequest(captureRequest, new b.C0030b(executor, captureCallback), ((a) this.f1425b).f1426a);
    }

    @Override // androidx.camera.camera2.b.a.b.a
    public CameraCaptureSession a() {
        return this.f1424a;
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f1426a;

        a(Handler handler) {
            this.f1426a = handler;
        }
    }
}
