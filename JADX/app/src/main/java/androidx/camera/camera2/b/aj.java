package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.c.a.b;
import androidx.camera.a.i;
import androidx.camera.camera2.b.d;
import androidx.lifecycle.LiveData;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    b.a<Void> f1494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f1495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f1496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.lifecycle.w<Integer> f1497d;
    private final boolean e;
    private final Executor f;
    private boolean g;
    private final d.c h;

    aj(d dVar, androidx.camera.camera2.b.a.e eVar, Executor executor) {
        d.c cVar = new d.c() { // from class: androidx.camera.camera2.b.aj.1
            @Override // androidx.camera.camera2.b.d.c
            public boolean onCaptureResult(TotalCaptureResult totalCaptureResult) {
                if (aj.this.f1494a != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == aj.this.f1495b) {
                        aj.this.f1494a.a((Void) null);
                        aj.this.f1494a = null;
                    }
                }
                return false;
            }
        };
        this.h = cVar;
        this.f1496c = dVar;
        this.f = executor;
        Boolean bool = (Boolean) eVar.a(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        this.e = bool != null && bool.booleanValue();
        this.f1497d = new androidx.lifecycle.w<>(0);
        dVar.b(cVar);
    }

    void a(boolean z) {
        if (this.g == z) {
            return;
        }
        this.g = z;
        if (z) {
            return;
        }
        if (this.f1495b) {
            this.f1495b = false;
            this.f1496c.b(false);
            a(this.f1497d, 0);
        }
        b.a<Void> aVar = this.f1494a;
        if (aVar != null) {
            aVar.a(new i.a("Camera is not active."));
            this.f1494a = null;
        }
    }

    LiveData<Integer> a() {
        return this.f1497d;
    }

    private <T> void a(androidx.lifecycle.w<T> wVar, T t) {
        if (androidx.camera.a.a.a.j.a()) {
            wVar.b(t);
        } else {
            wVar.a(t);
        }
    }
}
