package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraCharacteristics;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<CameraCharacteristics.Key<?>, Object> f1427a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CameraCharacteristics f1428b;

    private e(CameraCharacteristics cameraCharacteristics) {
        this.f1428b = cameraCharacteristics;
    }

    public static e a(CameraCharacteristics cameraCharacteristics) {
        return new e(cameraCharacteristics);
    }

    public <T> T a(CameraCharacteristics.Key<T> key) {
        synchronized (this) {
            T t = (T) this.f1427a.get(key);
            if (t != null) {
                return t;
            }
            T t2 = (T) this.f1428b.get(key);
            if (t2 != null) {
                this.f1427a.put((CameraCharacteristics.Key<?>) key, t2);
            }
            return t2;
        }
    }
}
