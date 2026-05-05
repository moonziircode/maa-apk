package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.a.a.ba;
import androidx.camera.a.a.g;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class s extends CameraCaptureSession.CaptureCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.a.a.e f1562a;

    s(androidx.camera.a.a.e eVar) {
        Objects.requireNonNull(eVar, "cameraCaptureCallback is null");
        this.f1562a = eVar;
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
        ba baVarB;
        super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        Object tag = captureRequest.getTag();
        if (tag != null) {
            androidx.core.f.f.a(tag instanceof ba, (Object) "The tagBundle object from the CaptureResult is not a TagBundle object.");
            baVarB = (ba) tag;
        } else {
            baVarB = ba.b();
        }
        this.f1562a.a(new c(baVarB, totalCaptureResult));
    }

    @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
    public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
        super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
        this.f1562a.a(new androidx.camera.a.a.g(g.a.ERROR));
    }
}
