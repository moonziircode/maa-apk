package androidx.camera.camera2.b;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import androidx.camera.a.a.y;
import androidx.camera.camera2.c.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class j {
    private static List<Surface> a(List<androidx.camera.a.a.z> list, Map<androidx.camera.a.a.z, Surface> map) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.a.a.z> it = list.iterator();
        while (it.hasNext()) {
            Surface surface = map.get(it.next());
            if (surface == null) {
                throw new IllegalArgumentException("DeferrableSurface not in configuredSurfaceMap");
            }
            arrayList.add(surface);
        }
        return arrayList;
    }

    private static void a(CaptureRequest.Builder builder, androidx.camera.a.a.y yVar) {
        androidx.camera.camera2.c.c cVarB = c.a.a(yVar).b();
        for (y.a aVar : cVarB.c()) {
            CaptureRequest.Key key = (CaptureRequest.Key) aVar.c();
            try {
                builder.set(key, cVarB.b(aVar));
            } catch (IllegalArgumentException unused) {
                androidx.camera.a.ai.d("CaptureRequestBuilder", "CaptureRequest.Key is not supported: " + key);
            }
        }
    }

    public static CaptureRequest a(androidx.camera.a.a.v vVar, CameraDevice cameraDevice, Map<androidx.camera.a.a.z, Surface> map) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        List<Surface> listA = a(vVar.b(), map);
        if (listA.isEmpty()) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(vVar.d());
        a(builderCreateCaptureRequest, vVar.c());
        if (vVar.c().a(androidx.camera.a.a.v.f1069a)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_ORIENTATION, (Integer) vVar.c().b(androidx.camera.a.a.v.f1069a));
        }
        if (vVar.c().a(androidx.camera.a.a.v.f1070b)) {
            builderCreateCaptureRequest.set(CaptureRequest.JPEG_QUALITY, Byte.valueOf(((Integer) vVar.c().b(androidx.camera.a.a.v.f1070b)).byteValue()));
        }
        Iterator<Surface> it = listA.iterator();
        while (it.hasNext()) {
            builderCreateCaptureRequest.addTarget(it.next());
        }
        builderCreateCaptureRequest.setTag(vVar.g());
        return builderCreateCaptureRequest.build();
    }

    public static CaptureRequest a(androidx.camera.a.a.v vVar, CameraDevice cameraDevice) throws CameraAccessException {
        if (cameraDevice == null) {
            return null;
        }
        CaptureRequest.Builder builderCreateCaptureRequest = cameraDevice.createCaptureRequest(vVar.d());
        a(builderCreateCaptureRequest, vVar.c());
        return builderCreateCaptureRequest.build();
    }
}
