package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import androidx.camera.camera2.b.a.b;
import androidx.camera.camera2.b.a.j;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class h extends g {
    h(CameraDevice cameraDevice, Object obj) {
        super(cameraDevice, obj);
    }

    static h b(CameraDevice cameraDevice, Handler handler) {
        return new h(cameraDevice, new j.a(handler));
    }

    @Override // androidx.camera.camera2.b.a.g, androidx.camera.camera2.b.a.j, androidx.camera.camera2.b.a.f.a
    public void a(androidx.camera.camera2.b.a.a.g gVar) throws CameraAccessException {
        a(this.f1441a, gVar);
        b.c cVar = new b.c(gVar.d(), gVar.c());
        List<androidx.camera.camera2.b.a.a.b> listB = gVar.b();
        Handler handler = ((j.a) androidx.core.f.f.a((j.a) this.f1442b)).f1443a;
        androidx.camera.camera2.b.a.a.a aVarE = gVar.e();
        if (aVarE != null) {
            InputConfiguration inputConfiguration = (InputConfiguration) aVarE.a();
            androidx.core.f.f.a(inputConfiguration);
            this.f1441a.createReprocessableCaptureSessionByConfigurations(inputConfiguration, androidx.camera.camera2.b.a.a.g.b(listB), cVar, handler);
        } else if (gVar.a() == 1) {
            this.f1441a.createConstrainedHighSpeedCaptureSession(a(listB), cVar, handler);
        } else {
            this.f1441a.createCaptureSessionByOutputConfigurations(androidx.camera.camera2.b.a.a.g.b(listB), cVar, handler);
        }
    }
}
