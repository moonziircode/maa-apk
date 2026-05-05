package androidx.camera.camera2.b;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
interface ae {

    public static abstract class a {
        void a(ae aeVar) {
        }

        void a(ae aeVar, Surface surface) {
        }

        void b(ae aeVar) {
        }

        void c(ae aeVar) {
        }

        void d(ae aeVar) {
        }

        void e(ae aeVar) {
        }

        void f(ae aeVar) {
        }
    }

    int a(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    int a(List<CaptureRequest> list, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

    CameraDevice a();

    com.google.a.a.a.a<Void> a(String str);

    a b();

    androidx.camera.camera2.b.a.b c();

    void d() throws CameraAccessException;

    void e() throws CameraAccessException;

    void f();
}
