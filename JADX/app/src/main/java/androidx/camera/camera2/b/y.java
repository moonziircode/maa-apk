package androidx.camera.camera2.b;

import android.hardware.camera2.CaptureRequest;
import androidx.c.a.b;
import androidx.camera.a.i;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.d;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f1585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f1586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f1587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1588d = false;
    private b.a<Integer> e;
    private d.c f;

    y(d dVar, androidx.camera.camera2.b.a.e eVar, Executor executor) {
        this.f1585a = dVar;
        this.f1586b = new z(eVar, 0);
        this.f1587c = executor;
    }

    void a(boolean z) {
        if (z == this.f1588d) {
            return;
        }
        this.f1588d = z;
        if (z) {
            return;
        }
        this.f1586b.a(0);
        a();
    }

    void a(a.C0028a c0028a) {
        c0028a.a(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.f1586b.a()));
    }

    private void a() {
        b.a<Integer> aVar = this.e;
        if (aVar != null) {
            aVar.a(new i.a("Cancelled by another setExposureCompensationIndex()"));
            this.e = null;
        }
        d.c cVar = this.f;
        if (cVar != null) {
            this.f1585a.a(cVar);
            this.f = null;
        }
    }
}
