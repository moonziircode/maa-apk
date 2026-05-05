package androidx.camera.camera2.b.a.c;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.a.a;
import androidx.camera.camera2.b.a.b.h;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public void a(int i, a.C0028a c0028a) {
        if (((h) androidx.camera.camera2.b.a.b.e.a(h.class)) == null) {
            return;
        }
        if (i == 0) {
            c0028a.a(CaptureRequest.CONTROL_ENABLE_ZSL, true);
        } else {
            if (i != 1) {
                return;
            }
            c0028a.a(CaptureRequest.CONTROL_ENABLE_ZSL, false);
        }
    }
}
