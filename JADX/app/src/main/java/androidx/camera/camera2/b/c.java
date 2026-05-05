package androidx.camera.camera2.b;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.os.Build;
import androidx.camera.a.a.a.e;
import androidx.camera.a.a.ba;
import androidx.camera.a.a.h;
import androidx.camera.a.a.i;

/* JADX INFO: loaded from: classes.dex */
public class c implements androidx.camera.a.a.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ba f1508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureResult f1509b;

    public c(ba baVar, CaptureResult captureResult) {
        this.f1508a = baVar;
        this.f1509b = captureResult;
    }

    @Override // androidx.camera.a.a.i
    public h.b a() {
        Integer num = (Integer) this.f1509b.get(CaptureResult.CONTROL_AF_MODE);
        if (num == null) {
            return h.b.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            if (iIntValue == 1 || iIntValue == 2) {
                return h.b.ON_MANUAL_AUTO;
            }
            if (iIntValue == 3 || iIntValue == 4) {
                return h.b.ON_CONTINUOUS_AUTO;
            }
            if (iIntValue != 5) {
                androidx.camera.a.ai.d("C2CameraCaptureResult", "Undefined af mode: " + num);
                return h.b.UNKNOWN;
            }
        }
        return h.b.OFF;
    }

    @Override // androidx.camera.a.a.i
    public h.c b() {
        Integer num = (Integer) this.f1509b.get(CaptureResult.CONTROL_AF_STATE);
        if (num == null) {
            return h.c.UNKNOWN;
        }
        switch (num.intValue()) {
            case 0:
                break;
            case 1:
            case 3:
            case 6:
                break;
            case 2:
                break;
            case 4:
                break;
            case 5:
                break;
            default:
                androidx.camera.a.ai.d("C2CameraCaptureResult", "Undefined af state: " + num);
                break;
        }
        return h.c.UNKNOWN;
    }

    @Override // androidx.camera.a.a.i
    public h.a c() {
        Integer num = (Integer) this.f1509b.get(CaptureResult.CONTROL_AE_STATE);
        if (num == null) {
            return h.a.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return h.a.INACTIVE;
        }
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                return h.a.CONVERGED;
            }
            if (iIntValue == 3) {
                return h.a.LOCKED;
            }
            if (iIntValue == 4) {
                return h.a.FLASH_REQUIRED;
            }
            if (iIntValue != 5) {
                androidx.camera.a.ai.d("C2CameraCaptureResult", "Undefined ae state: " + num);
                return h.a.UNKNOWN;
            }
        }
        return h.a.SEARCHING;
    }

    @Override // androidx.camera.a.a.i
    public h.d d() {
        Integer num = (Integer) this.f1509b.get(CaptureResult.CONTROL_AWB_STATE);
        if (num == null) {
            return h.d.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return h.d.INACTIVE;
        }
        if (iIntValue == 1) {
            return h.d.METERING;
        }
        if (iIntValue == 2) {
            return h.d.CONVERGED;
        }
        if (iIntValue == 3) {
            return h.d.LOCKED;
        }
        androidx.camera.a.ai.d("C2CameraCaptureResult", "Undefined awb state: " + num);
        return h.d.UNKNOWN;
    }

    @Override // androidx.camera.a.a.i
    public h.e e() {
        Integer num = (Integer) this.f1509b.get(CaptureResult.FLASH_STATE);
        if (num == null) {
            return h.e.UNKNOWN;
        }
        int iIntValue = num.intValue();
        if (iIntValue == 0 || iIntValue == 1) {
            return h.e.NONE;
        }
        if (iIntValue == 2) {
            return h.e.READY;
        }
        if (iIntValue == 3 || iIntValue == 4) {
            return h.e.FIRED;
        }
        androidx.camera.a.ai.d("C2CameraCaptureResult", "Undefined flash state: " + num);
        return h.e.UNKNOWN;
    }

    @Override // androidx.camera.a.a.i
    public long f() {
        Long l = (Long) this.f1509b.get(CaptureResult.SENSOR_TIMESTAMP);
        if (l == null) {
            return -1L;
        }
        return l.longValue();
    }

    @Override // androidx.camera.a.a.i
    public ba g() {
        return this.f1508a;
    }

    @Override // androidx.camera.a.a.i
    public void a(e.a aVar) {
        Integer num;
        i.CC.$default$a(this, aVar);
        Rect rect = (Rect) this.f1509b.get(CaptureResult.SCALER_CROP_REGION);
        if (rect != null) {
            aVar.a(rect.width()).b(rect.height());
        }
        Integer num2 = (Integer) this.f1509b.get(CaptureResult.JPEG_ORIENTATION);
        if (num2 != null) {
            aVar.c(num2.intValue());
        }
        Long l = (Long) this.f1509b.get(CaptureResult.SENSOR_EXPOSURE_TIME);
        if (l != null) {
            aVar.a(l.longValue());
        }
        Float f = (Float) this.f1509b.get(CaptureResult.LENS_APERTURE);
        if (f != null) {
            aVar.a(f.floatValue());
        }
        Integer numValueOf = (Integer) this.f1509b.get(CaptureResult.SENSOR_SENSITIVITY);
        if (numValueOf != null) {
            if (Build.VERSION.SDK_INT >= 24 && (num = (Integer) this.f1509b.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST)) != null) {
                numValueOf = Integer.valueOf(numValueOf.intValue() * ((int) (num.intValue() / 100.0f)));
            }
            aVar.d(numValueOf.intValue());
        }
        Float f2 = (Float) this.f1509b.get(CaptureResult.LENS_FOCAL_LENGTH);
        if (f2 != null) {
            aVar.b(f2.floatValue());
        }
        Integer num3 = (Integer) this.f1509b.get(CaptureResult.CONTROL_AWB_MODE);
        if (num3 != null) {
            e.b bVar = e.b.AUTO;
            if (num3.intValue() == 0) {
                bVar = e.b.MANUAL;
            }
            aVar.a(bVar);
        }
    }
}
