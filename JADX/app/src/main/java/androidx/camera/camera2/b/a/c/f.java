package androidx.camera.camera2.b.a.c;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.b.a.b.m;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1423a;

    public f() {
        this.f1423a = ((m) androidx.camera.camera2.b.a.b.e.a(m.class)) != null;
    }

    public boolean a(List<CaptureRequest> list, boolean z) {
        if (this.f1423a && z) {
            Iterator<CaptureRequest> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next().get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }
}
