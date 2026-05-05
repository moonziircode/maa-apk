package androidx.camera.a;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: loaded from: classes.dex */
public abstract class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Rational f1107a;

    protected abstract PointF a(float f, float f2);

    public al() {
        this(null);
    }

    public al(Rational rational) {
        this.f1107a = rational;
    }

    public final ak a(float f, float f2, float f3) {
        PointF pointFA = a(f, f2);
        return new ak(pointFA.x, pointFA.y, f3, this.f1107a);
    }
}
