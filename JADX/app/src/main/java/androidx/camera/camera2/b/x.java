package androidx.camera.camera2.b;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.c.a.b;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.ak;

/* JADX INFO: loaded from: classes.dex */
final class x implements ak.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.e f1581a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b.a<Void> f1583c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Rect f1582b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Rect f1584d = null;

    @Override // androidx.camera.camera2.b.ak.a
    public float a() {
        return 1.0f;
    }

    x(androidx.camera.camera2.b.a.e eVar) {
        this.f1581a = eVar;
    }

    @Override // androidx.camera.camera2.b.ak.a
    public float b() {
        Float f = (Float) this.f1581a.a(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM);
        if (f == null) {
            return 1.0f;
        }
        return f.floatValue();
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(a.C0028a c0028a) {
        if (this.f1582b != null) {
            c0028a.a(CaptureRequest.SCALER_CROP_REGION, this.f1582b);
        }
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void c() {
        this.f1584d = null;
        this.f1582b = null;
        b.a<Void> aVar = this.f1583c;
        if (aVar != null) {
            aVar.a(new i.a("Camera is not active."));
            this.f1583c = null;
        }
    }

    private Rect e() {
        return (Rect) androidx.core.f.f.a((Rect) this.f1581a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }

    private static Rect a(Rect rect, float f) {
        float fWidth = rect.width() / f;
        float fHeight = rect.height() / f;
        float fWidth2 = (rect.width() - fWidth) / 2.0f;
        float fHeight2 = (rect.height() - fHeight) / 2.0f;
        return new Rect((int) fWidth2, (int) fHeight2, (int) (fWidth2 + fWidth), (int) (fHeight2 + fHeight));
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(float f, b.a<Void> aVar) {
        this.f1582b = a(e(), f);
        b.a<Void> aVar2 = this.f1583c;
        if (aVar2 != null) {
            aVar2.a(new i.a("There is a new zoomRatio being set"));
        }
        this.f1584d = this.f1582b;
        this.f1583c = aVar;
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(TotalCaptureResult totalCaptureResult) {
        if (this.f1583c != null) {
            CaptureRequest request = totalCaptureResult.getRequest();
            Rect rect = request == null ? null : (Rect) request.get(CaptureRequest.SCALER_CROP_REGION);
            Rect rect2 = this.f1584d;
            if (rect2 == null || !rect2.equals(rect)) {
                return;
            }
            this.f1583c.a((Void) null);
            this.f1583c = null;
            this.f1584d = null;
        }
    }

    @Override // androidx.camera.camera2.b.ak.a
    public Rect d() {
        Rect rect = this.f1582b;
        return rect != null ? rect : e();
    }
}
