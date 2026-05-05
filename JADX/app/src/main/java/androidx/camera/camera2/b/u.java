package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCaptureSession;
import androidx.camera.a.a.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class u {
    static CameraCaptureSession.CaptureCallback a(androidx.camera.a.a.e eVar) {
        if (eVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        a(eVar, arrayList);
        if (arrayList.size() == 1) {
            return (CameraCaptureSession.CaptureCallback) arrayList.get(0);
        }
        return h.a(arrayList);
    }

    static void a(androidx.camera.a.a.e eVar, List<CameraCaptureSession.CaptureCallback> list) {
        if (eVar instanceof f.a) {
            Iterator<androidx.camera.a.a.e> it = ((f.a) eVar).b().iterator();
            while (it.hasNext()) {
                a(it.next(), list);
            }
        } else if (eVar instanceof t) {
            list.add(((t) eVar).b());
        } else {
            list.add(new s(eVar));
        }
    }
}
