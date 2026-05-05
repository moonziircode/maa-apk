package androidx.camera.camera2.b.a.b;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.a.a.as;

/* JADX INFO: loaded from: classes.dex */
public class b implements as {
    public int a() {
        return 2;
    }

    static boolean a(androidx.camera.camera2.b.a.e eVar) {
        Integer num = (Integer) eVar.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        return num != null && num.intValue() == 2 && Build.VERSION.SDK_INT == 21;
    }
}
