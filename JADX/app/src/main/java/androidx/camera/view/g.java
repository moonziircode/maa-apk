package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Size;
import androidx.camera.a.al;

/* JADX INFO: loaded from: classes.dex */
class g extends al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final PointF f1661a = new PointF(2.0f, 2.0f);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f1662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Matrix f1663c;

    g(e eVar) {
        this.f1662b = eVar;
    }

    @Override // androidx.camera.a.al
    protected PointF a(float f, float f2) {
        float[] fArr = {f, f2};
        synchronized (this) {
            Matrix matrix = this.f1663c;
            if (matrix == null) {
                return f1661a;
            }
            matrix.mapPoints(fArr);
            return new PointF(fArr[0], fArr[1]);
        }
    }

    void a(Size size, int i) {
        androidx.camera.a.a.a.j.b();
        synchronized (this) {
            if (size.getWidth() != 0 && size.getHeight() != 0) {
                this.f1663c = this.f1662b.b(size, i);
                return;
            }
            this.f1663c = null;
        }
    }
}
