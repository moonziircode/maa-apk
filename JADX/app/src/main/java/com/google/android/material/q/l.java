package com.google.android.material.q;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f8703a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f8704b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f8705c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f8706d = new PointF();
    private final Path e = new Path();
    private final Path f = new Path();
    private final m g = new m();
    private final float[] h = new float[2];
    private final float[] i = new float[2];
    private boolean j = true;

    public interface a {
        void a(m mVar, Matrix matrix, int i);

        void b(m mVar, Matrix matrix, int i);
    }

    private float b(int i) {
        return (i + 1) * 90;
    }

    public l() {
        for (int i = 0; i < 4; i++) {
            this.f8703a[i] = new m();
            this.f8704b[i] = new Matrix();
            this.f8705c[i] = new Matrix();
        }
    }

    public void a(k kVar, float f, RectF rectF, Path path) {
        a(kVar, f, rectF, null, path);
    }

    public void a(k kVar, float f, RectF rectF, a aVar, Path path) {
        path.rewind();
        this.e.rewind();
        this.f.rewind();
        this.f.addRect(rectF, Path.Direction.CW);
        b bVar = new b(kVar, f, rectF, aVar, path);
        for (int i = 0; i < 4; i++) {
            a(bVar, i);
            a(i);
        }
        for (int i2 = 0; i2 < 4; i2++) {
            b(bVar, i2);
            c(bVar, i2);
        }
        path.close();
        this.e.close();
        if (Build.VERSION.SDK_INT < 19 || this.e.isEmpty()) {
            return;
        }
        path.op(this.e, Path.Op.UNION);
    }

    private void a(b bVar, int i) {
        a(i, bVar.f8707a).a(this.f8703a[i], 90.0f, bVar.e, bVar.f8709c, b(i, bVar.f8707a));
        float fB = b(i);
        this.f8704b[i].reset();
        a(i, bVar.f8709c, this.f8706d);
        this.f8704b[i].setTranslate(this.f8706d.x, this.f8706d.y);
        this.f8704b[i].preRotate(fB);
    }

    private void a(int i) {
        this.h[0] = this.f8703a[i].d();
        this.h[1] = this.f8703a[i].e();
        this.f8704b[i].mapPoints(this.h);
        float fB = b(i);
        this.f8705c[i].reset();
        Matrix matrix = this.f8705c[i];
        float[] fArr = this.h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f8705c[i].preRotate(fB);
    }

    private void b(b bVar, int i) {
        this.h[0] = this.f8703a[i].b();
        this.h[1] = this.f8703a[i].c();
        this.f8704b[i].mapPoints(this.h);
        if (i == 0) {
            Path path = bVar.f8708b;
            float[] fArr = this.h;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = bVar.f8708b;
            float[] fArr2 = this.h;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.f8703a[i].a(this.f8704b[i], bVar.f8708b);
        if (bVar.f8710d != null) {
            bVar.f8710d.a(this.f8703a[i], this.f8704b[i], i);
        }
    }

    private void c(b bVar, int i) {
        int i2 = (i + 1) % 4;
        this.h[0] = this.f8703a[i].d();
        this.h[1] = this.f8703a[i].e();
        this.f8704b[i].mapPoints(this.h);
        this.i[0] = this.f8703a[i2].b();
        this.i[1] = this.f8703a[i2].c();
        this.f8704b[i2].mapPoints(this.i);
        float f = this.h[0];
        float[] fArr = this.i;
        float fMax = Math.max(((float) Math.hypot(f - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fA = a(bVar.f8709c, i);
        this.g.a(0.0f, 0.0f);
        f fVarC = c(i, bVar.f8707a);
        fVarC.a(fMax, fA, bVar.e, this.g);
        Path path = new Path();
        this.g.a(this.f8705c[i], path);
        if (this.j && Build.VERSION.SDK_INT >= 19 && (fVarC.f() || a(path, i) || a(path, i2))) {
            path.op(path, this.f, Path.Op.DIFFERENCE);
            this.h[0] = this.g.b();
            this.h[1] = this.g.c();
            this.f8705c[i].mapPoints(this.h);
            Path path2 = this.e;
            float[] fArr2 = this.h;
            path2.moveTo(fArr2[0], fArr2[1]);
            this.g.a(this.f8705c[i], this.e);
        } else {
            this.g.a(this.f8705c[i], bVar.f8708b);
        }
        if (bVar.f8710d != null) {
            bVar.f8710d.b(this.g, this.f8705c[i], i);
        }
    }

    private boolean a(Path path, int i) {
        Path path2 = new Path();
        this.f8703a[i].a(this.f8704b[i], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private float a(RectF rectF, int i) {
        this.h[0] = this.f8703a[i].f8713c;
        this.h[1] = this.f8703a[i].f8714d;
        this.f8704b[i].mapPoints(this.h);
        if (i == 1 || i == 3) {
            return Math.abs(rectF.centerX() - this.h[0]);
        }
        return Math.abs(rectF.centerY() - this.h[1]);
    }

    private d a(int i, k kVar) {
        if (i == 1) {
            return kVar.d();
        }
        if (i == 2) {
            return kVar.e();
        }
        if (i == 3) {
            return kVar.b();
        }
        return kVar.c();
    }

    private c b(int i, k kVar) {
        if (i == 1) {
            return kVar.h();
        }
        if (i == 2) {
            return kVar.i();
        }
        if (i == 3) {
            return kVar.f();
        }
        return kVar.g();
    }

    private f c(int i, k kVar) {
        if (i == 1) {
            return kVar.m();
        }
        if (i == 2) {
            return kVar.j();
        }
        if (i == 3) {
            return kVar.k();
        }
        return kVar.l();
    }

    private void a(int i, RectF rectF, PointF pointF) {
        if (i == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i == 3) {
            pointF.set(rectF.left, rectF.top);
        } else {
            pointF.set(rectF.right, rectF.top);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f8707a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f8708b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f8709c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final a f8710d;
        public final float e;

        b(k kVar, float f, RectF rectF, a aVar, Path path) {
            this.f8710d = aVar;
            this.f8707a = kVar;
            this.e = f;
            this.f8709c = rectF;
            this.f8708b = path;
        }
    }
}
