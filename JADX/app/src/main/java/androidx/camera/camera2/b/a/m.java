package androidx.camera.camera2.b.a;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class m extends l {
    m(Context context) {
        super(context);
    }

    @Override // androidx.camera.camera2.b.a.l, androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public void a(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws a {
        try {
            this.f1455a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw a.a(e);
        }
    }

    @Override // androidx.camera.camera2.b.a.l, androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public CameraCharacteristics a(String str) throws a {
        try {
            return this.f1455a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw a.a(e);
        }
    }
}
