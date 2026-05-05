package androidx.camera.camera2.b.a.c;

import android.hardware.camera2.CaptureRequest;
import android.util.Range;
import androidx.camera.a.a.at;
import androidx.camera.camera2.a.a;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Range<Integer> f1421a;

    public a(at atVar) {
        androidx.camera.camera2.b.a.b.a aVar = (androidx.camera.camera2.b.a.b.a) atVar.a(androidx.camera.camera2.b.a.b.a.class);
        if (aVar == null) {
            this.f1421a = null;
        } else {
            this.f1421a = aVar.a();
        }
    }

    public void a(a.C0028a c0028a) {
        if (this.f1421a != null) {
            c0028a.a(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, this.f1421a);
        }
    }
}
