package androidx.camera.camera2.b.a.a;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
class e extends d {
    @Override // androidx.camera.camera2.b.a.a.d, androidx.camera.camera2.b.a.a.c, androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public String a() {
        return null;
    }

    e(Surface surface) {
        super(new OutputConfiguration(surface));
    }

    e(Object obj) {
        super(obj);
    }

    static e c(OutputConfiguration outputConfiguration) {
        return new e(outputConfiguration);
    }

    @Override // androidx.camera.camera2.b.a.a.d, androidx.camera.camera2.b.a.a.c, androidx.camera.camera2.b.a.a.f, androidx.camera.camera2.b.a.a.b.a
    public Object c() {
        androidx.core.f.f.a(this.f1355a instanceof OutputConfiguration);
        return this.f1355a;
    }
}
