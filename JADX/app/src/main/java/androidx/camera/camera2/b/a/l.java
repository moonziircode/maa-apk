package androidx.camera.camera2.b.a;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class l extends n {
    l(Context context) {
        super(context, null);
    }

    static l a(Context context) {
        return new l(context);
    }

    @Override // androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1455a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @Override // androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public void a(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1455a.unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public void a(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws a {
        try {
            this.f1455a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw a.a(e);
        } catch (IllegalArgumentException e2) {
            throw e2;
        } catch (SecurityException e3) {
        } catch (RuntimeException e4) {
            if (b(e4)) {
                a(e4);
            }
            throw e4;
        }
    }

    @Override // androidx.camera.camera2.b.a.n, androidx.camera.camera2.b.a.k.b
    public CameraCharacteristics a(String str) throws a {
        try {
            return super.a(str);
        } catch (RuntimeException e) {
            if (b(e)) {
                a(e);
            }
            throw e;
        }
    }

    private void a(Throwable th) throws a {
        throw new a(10001, th);
    }

    private boolean b(Throwable th) {
        return Build.VERSION.SDK_INT == 28 && c(th);
    }

    private static boolean c(Throwable th) {
        StackTraceElement[] stackTrace;
        if (!th.getClass().equals(RuntimeException.class) || (stackTrace = th.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }
}
