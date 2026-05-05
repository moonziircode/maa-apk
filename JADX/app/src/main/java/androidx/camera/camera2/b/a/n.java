package androidx.camera.camera2.b.a;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Handler;
import androidx.camera.camera2.b.a.f;
import androidx.camera.camera2.b.a.k;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class n implements k.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final CameraManager f1455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f1456b;

    n(Context context, Object obj) {
        this.f1455a = (CameraManager) context.getSystemService("camera");
        this.f1456b = obj;
    }

    static n b(Context context, Handler handler) {
        return new n(context, new a(handler));
    }

    @Override // androidx.camera.camera2.b.a.k.b
    public String[] a() throws androidx.camera.camera2.b.a.a {
        try {
            return this.f1455a.getCameraIdList();
        } catch (CameraAccessException e) {
            throw androidx.camera.camera2.b.a.a.a(e);
        }
    }

    @Override // androidx.camera.camera2.b.a.k.b
    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        if (executor == null) {
            throw new IllegalArgumentException("executor was null");
        }
        k.a aVar = null;
        a aVar2 = (a) this.f1456b;
        if (availabilityCallback != null) {
            synchronized (aVar2.f1457a) {
                aVar = aVar2.f1457a.get(availabilityCallback);
                if (aVar == null) {
                    aVar = new k.a(executor, availabilityCallback);
                    aVar2.f1457a.put(availabilityCallback, aVar);
                }
            }
        }
        this.f1455a.registerAvailabilityCallback(aVar, aVar2.f1458b);
    }

    @Override // androidx.camera.camera2.b.a.k.b
    public void a(CameraManager.AvailabilityCallback availabilityCallback) {
        k.a aVarRemove;
        if (availabilityCallback != null) {
            a aVar = (a) this.f1456b;
            synchronized (aVar.f1457a) {
                aVarRemove = aVar.f1457a.remove(availabilityCallback);
            }
        } else {
            aVarRemove = null;
        }
        if (aVarRemove != null) {
            aVarRemove.a();
        }
        this.f1455a.unregisterAvailabilityCallback(aVarRemove);
    }

    @Override // androidx.camera.camera2.b.a.k.b
    public CameraCharacteristics a(String str) throws androidx.camera.camera2.b.a.a {
        try {
            return this.f1455a.getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw androidx.camera.camera2.b.a.a.a(e);
        }
    }

    @Override // androidx.camera.camera2.b.a.k.b
    public void a(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws androidx.camera.camera2.b.a.a {
        androidx.core.f.f.a(executor);
        androidx.core.f.f.a(stateCallback);
        try {
            this.f1455a.openCamera(str, new f.b(executor, stateCallback), ((a) this.f1456b).f1458b);
        } catch (CameraAccessException e) {
            throw androidx.camera.camera2.b.a.a.a(e);
        }
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Map<CameraManager.AvailabilityCallback, k.a> f1457a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Handler f1458b;

        a(Handler handler) {
            this.f1458b = handler;
        }
    }
}
