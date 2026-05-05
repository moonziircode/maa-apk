package androidx.camera.camera2.a;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.a.a.am;
import androidx.camera.a.a.an;
import androidx.camera.a.a.aq;
import androidx.camera.a.a.y;
import androidx.camera.a.r;
import androidx.camera.camera2.c.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.camera.camera2.c.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.a<Integer> f1333a = y.a.a("camera2.captureRequest.templateType", Integer.TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.a<CameraDevice.StateCallback> f1334b = y.a.a("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y.a<CameraCaptureSession.StateCallback> f1335c = y.a.a("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y.a<CameraCaptureSession.CaptureCallback> f1336d = y.a.a("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class);
    public static final y.a<c> e = y.a.a("camera2.cameraEvent.callback", c.class);
    public static final y.a<Object> f = y.a.a("camera2.captureRequest.tag", Object.class);

    public a(y yVar) {
        super(yVar);
    }

    public static y.a<Object> a(CaptureRequest.Key<?> key) {
        return y.a.a("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    public androidx.camera.camera2.c.c a() {
        return c.a.a(b_()).b();
    }

    public int a(int i) {
        return ((Integer) b_().a(f1333a, Integer.valueOf(i))).intValue();
    }

    public CameraDevice.StateCallback a(CameraDevice.StateCallback stateCallback) {
        return (CameraDevice.StateCallback) b_().a(f1334b, stateCallback);
    }

    public CameraCaptureSession.StateCallback a(CameraCaptureSession.StateCallback stateCallback) {
        return (CameraCaptureSession.StateCallback) b_().a(f1335c, stateCallback);
    }

    public CameraCaptureSession.CaptureCallback a(CameraCaptureSession.CaptureCallback captureCallback) {
        return (CameraCaptureSession.CaptureCallback) b_().a(f1336d, captureCallback);
    }

    public c a(c cVar) {
        return (c) b_().a(e, cVar);
    }

    public Object a(Object obj) {
        return b_().a(f, obj);
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.a.a$a, reason: collision with other inner class name */
    public static final class C0028a implements r<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final an f1337a = an.a();

        @Override // androidx.camera.a.r
        public am a() {
            return this.f1337a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> C0028a a(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f1337a.b(a.a((CaptureRequest.Key<?>) key), valuet);
            return this;
        }

        public a b() {
            return new a(aq.b(this.f1337a));
        }
    }
}
