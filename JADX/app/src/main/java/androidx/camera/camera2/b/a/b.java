package androidx.camera.camera2.b.a;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f1367a;

    interface a {
        int a(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        int a(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException;

        CameraCaptureSession a();
    }

    private b(CameraCaptureSession cameraCaptureSession, Handler handler) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f1367a = new androidx.camera.camera2.b.a.c(cameraCaptureSession);
        } else {
            this.f1367a = d.a(cameraCaptureSession, handler);
        }
    }

    public static b a(CameraCaptureSession cameraCaptureSession, Handler handler) {
        return new b(cameraCaptureSession, handler);
    }

    public CameraCaptureSession a() {
        return this.f1367a.a();
    }

    public int a(List<CaptureRequest> list, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1367a.a(list, executor, captureCallback);
    }

    public int a(CaptureRequest captureRequest, Executor executor, CameraCaptureSession.CaptureCallback captureCallback) throws CameraAccessException {
        return this.f1367a.a(captureRequest, executor, captureCallback);
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.b.a.b$b, reason: collision with other inner class name */
    static final class C0030b extends CameraCaptureSession.CaptureCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.CaptureCallback f1368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1369b;

        C0030b(Executor executor, CameraCaptureSession.CaptureCallback captureCallback) {
            this.f1369b = executor;
            this.f1368a = captureCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final long j, final long j2) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.1
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureStarted(cameraCaptureSession, captureRequest, j, j2);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureResult captureResult) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.2
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureProgressed(cameraCaptureSession, captureRequest, captureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final TotalCaptureResult totalCaptureResult) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.3
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final CaptureFailure captureFailure) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.4
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(final CameraCaptureSession cameraCaptureSession, final int i, final long j) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.5
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureSequenceCompleted(cameraCaptureSession, i, j);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceAborted(final CameraCaptureSession cameraCaptureSession, final int i) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.6
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureSequenceAborted(cameraCaptureSession, i);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureBufferLost(final CameraCaptureSession cameraCaptureSession, final CaptureRequest captureRequest, final Surface surface, final long j) {
            this.f1369b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.b.7
                @Override // java.lang.Runnable
                public void run() {
                    C0030b.this.f1368a.onCaptureBufferLost(cameraCaptureSession, captureRequest, surface, j);
                }
            });
        }
    }

    static final class c extends CameraCaptureSession.StateCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final CameraCaptureSession.StateCallback f1397a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Executor f1398b;

        c(Executor executor, CameraCaptureSession.StateCallback stateCallback) {
            this.f1398b = executor;
            this.f1397a = stateCallback;
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.1
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onConfigured(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.2
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onConfigureFailed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onReady(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.3
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onReady(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.4
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onActive(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onCaptureQueueEmpty(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.5
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onCaptureQueueEmpty(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onClosed(final CameraCaptureSession cameraCaptureSession) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.6
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onClosed(cameraCaptureSession);
                }
            });
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onSurfacePrepared(final CameraCaptureSession cameraCaptureSession, final Surface surface) {
            this.f1398b.execute(new Runnable() { // from class: androidx.camera.camera2.b.a.b.c.7
                @Override // java.lang.Runnable
                public void run() {
                    c.this.f1397a.onSurfacePrepared(cameraCaptureSession, surface);
                }
            });
        }
    }
}
