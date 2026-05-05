package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.view.Surface;
import androidx.camera.a.ai;
import androidx.camera.camera2.b.a.b;
import androidx.camera.camera2.b.a.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class j implements f.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraDevice f1441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1442b;

    j(CameraDevice cameraDevice, Object obj) {
        this.f1441a = (CameraDevice) androidx.core.f.f.a(cameraDevice);
        this.f1442b = obj;
    }

    static j c(CameraDevice cameraDevice, Handler handler) {
        return new j(cameraDevice, new a(handler));
    }

    static List<Surface> a(List<androidx.camera.camera2.b.a.a.b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<androidx.camera.camera2.b.a.a.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().b());
        }
        return arrayList;
    }

    static void a(CameraDevice cameraDevice, androidx.camera.camera2.b.a.a.g gVar) {
        androidx.core.f.f.a(cameraDevice);
        androidx.core.f.f.a(gVar);
        androidx.core.f.f.a(gVar.c());
        List<androidx.camera.camera2.b.a.a.b> listB = gVar.b();
        if (listB == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (gVar.d() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        a(cameraDevice, listB);
    }

    private static void a(CameraDevice cameraDevice, List<androidx.camera.camera2.b.a.a.b> list) {
        String id2 = cameraDevice.getId();
        Iterator<androidx.camera.camera2.b.a.a.b> it = list.iterator();
        while (it.hasNext()) {
            String strA = it.next().a();
            if (strA != null && !strA.isEmpty()) {
                ai.c("CameraDeviceCompat", "Camera " + id2 + ": Camera doesn't support physicalCameraId " + strA + ". Ignoring.");
            }
        }
    }

    void a(CameraDevice cameraDevice, List<Surface> list, CameraCaptureSession.StateCallback stateCallback, Handler handler) throws CameraAccessException {
        cameraDevice.createCaptureSession(list, stateCallback, handler);
    }

    @Override // androidx.camera.camera2.b.a.f.a
    public void a(androidx.camera.camera2.b.a.a.g gVar) throws CameraAccessException {
        a(this.f1441a, gVar);
        if (gVar.e() != null) {
            throw new IllegalArgumentException("Reprocessing sessions not supported until API 23");
        }
        if (gVar.a() == 1) {
            throw new IllegalArgumentException("High speed capture sessions not supported until API 23");
        }
        b.c cVar = new b.c(gVar.d(), gVar.c());
        a(this.f1441a, a(gVar.b()), cVar, ((a) this.f1442b).f1443a);
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Handler f1443a;

        a(Handler handler) {
            this.f1443a = handler;
        }
    }
}
