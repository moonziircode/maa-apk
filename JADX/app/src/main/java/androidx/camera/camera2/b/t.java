package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCaptureSession;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class t extends androidx.camera.a.a.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CameraCaptureSession.CaptureCallback f1563a;

    private t(CameraCaptureSession.CaptureCallback captureCallback) {
        Objects.requireNonNull(captureCallback, "captureCallback is null");
        this.f1563a = captureCallback;
    }

    static t a(CameraCaptureSession.CaptureCallback captureCallback) {
        return new t(captureCallback);
    }

    CameraCaptureSession.CaptureCallback b() {
        return this.f1563a;
    }
}
