package androidx.camera.camera2.b;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import androidx.c.a.b;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.ak;

/* JADX INFO: loaded from: classes.dex */
final class a implements ak.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.e f1339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Range<Float> f1340b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b.a<Void> f1342d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f1341c = 1.0f;
    private float e = 1.0f;

    a(androidx.camera.camera2.b.a.e eVar) {
        this.f1339a = eVar;
        this.f1340b = (Range) eVar.a(CameraCharacteristics.CONTROL_ZOOM_RATIO_RANGE);
    }

    @Override // androidx.camera.camera2.b.ak.a
    public float a() {
        return ((Float) this.f1340b.getLower()).floatValue();
    }

    @Override // androidx.camera.camera2.b.ak.a
    public float b() {
        return ((Float) this.f1340b.getUpper()).floatValue();
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(a.C0028a c0028a) {
        c0028a.a(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(this.f1341c));
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void c() {
        this.f1341c = 1.0f;
        b.a<Void> aVar = this.f1342d;
        if (aVar != null) {
            aVar.a(new i.a("Camera is not active."));
            this.f1342d = null;
        }
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(float f, b.a<Void> aVar) {
        this.f1341c = f;
        b.a<Void> aVar2 = this.f1342d;
        if (aVar2 != null) {
            aVar2.a(new i.a("There is a new zoomRatio being set"));
        }
        this.e = this.f1341c;
        this.f1342d = aVar;
    }

    @Override // androidx.camera.camera2.b.ak.a
    public void a(TotalCaptureResult totalCaptureResult) {
        Float f;
        if (this.f1342d == null || (f = (Float) totalCaptureResult.get(CaptureResult.CONTROL_ZOOM_RATIO)) == null) {
            return;
        }
        if (this.e == f.floatValue()) {
            this.f1342d.a((Void) null);
            this.f1342d = null;
        }
    }

    @Override // androidx.camera.camera2.b.ak.a
    public Rect d() {
        return (Rect) androidx.core.f.f.a((Rect) this.f1339a.a(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE));
    }
}
