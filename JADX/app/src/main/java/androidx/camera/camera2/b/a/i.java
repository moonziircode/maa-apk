package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: loaded from: classes.dex */
class i extends h {
    i(CameraDevice cameraDevice) {
        super((CameraDevice) androidx.core.f.f.a(cameraDevice), null);
    }

    @Override // androidx.camera.camera2.b.a.h, androidx.camera.camera2.b.a.g, androidx.camera.camera2.b.a.j, androidx.camera.camera2.b.a.f.a
    public void a(androidx.camera.camera2.b.a.a.g gVar) throws CameraAccessException {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) gVar.f();
        androidx.core.f.f.a(sessionConfiguration);
        this.f1441a.createCaptureSession(sessionConfiguration);
    }
}
