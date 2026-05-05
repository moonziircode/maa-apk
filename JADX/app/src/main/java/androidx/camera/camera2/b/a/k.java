package androidx.camera.camera2.b.a;

import android.content.Context;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f1444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, e> f1445b = new ArrayMap(4);

    private k(b bVar) {
        this.f1444a = bVar;
    }

    public static k a(Context context) {
        return a(context, androidx.camera.a.a.a.i.a());
    }

    public static k a(Context context, Handler handler) {
        return new k(b.CC.a(context, handler));
    }

    public String[] a() throws androidx.camera.camera2.b.a.a {
        return this.f1444a.a();
    }

    public void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1444a.a(executor, availabilityCallback);
    }

    public void a(CameraManager.AvailabilityCallback availabilityCallback) {
        this.f1444a.a(availabilityCallback);
    }

    public e a(String str) throws androidx.camera.camera2.b.a.a {
        e eVarA;
        synchronized (this.f1445b) {
            eVarA = this.f1445b.get(str);
            if (eVarA == null) {
                eVarA = e.a(this.f1444a.a(str));
                this.f1445b.put(str, eVarA);
            }
        }
        return eVarA;
    }

    public void a(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws androidx.camera.camera2.b.a.a {
        this.f1444a.a(str, executor, stateCallback);
    }

    public interface b {
        CameraCharacteristics a(String str) throws androidx.camera.camera2.b.a.a;

        void a(CameraManager.AvailabilityCallback availabilityCallback);

        void a(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws androidx.camera.camera2.b.a.a;

        void a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback);

        String[] a() throws androidx.camera.camera2.b.a.a;

        /* JADX INFO: renamed from: androidx.camera.camera2.b.a.k$b$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static b a(Context context, Handler handler) {
                if (Build.VERSION.SDK_INT >= 29) {
                    return new m(context);
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    return l.a(context);
                }
                return n.b(context, handler);
            }
        }
    }

    static final class a extends CameraManager.AvailabilityCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraManager.AvailabilityCallback f1446a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object f1448c = new Object();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f1449d = false;

        a(Executor executor, CameraManager.AvailabilityCallback availabilityCallback) {
            this.f1447b = executor;
            this.f1446a = availabilityCallback;
        }

        void a() {
            synchronized (this.f1448c) {
                this.f1449d = true;
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAccessPrioritiesChanged() {
            synchronized (this.f1448c) {
                if (!this.f1449d) {
                    this.f1447b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.k.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.f1446a.onCameraAccessPrioritiesChanged();
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraAvailable(final String str) {
            synchronized (this.f1448c) {
                if (!this.f1449d) {
                    this.f1447b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.k.a.2
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.f1446a.onCameraAvailable(str);
                        }
                    });
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public void onCameraUnavailable(final String str) {
            synchronized (this.f1448c) {
                if (!this.f1449d) {
                    this.f1447b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.k.a.3
                        @Override // java.lang.Runnable
                        public void run() {
                            a.this.f1446a.onCameraUnavailable(str);
                        }
                    });
                }
            }
        }
    }
}
