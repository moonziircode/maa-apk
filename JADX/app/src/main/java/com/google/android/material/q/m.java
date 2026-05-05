package com.google.android.material.q;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public float f8711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public float f8712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public float f8713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public float f8714d;

    @Deprecated
    public float e;

    @Deprecated
    public float f;
    private final List<e> g = new ArrayList();
    private final List<f> h = new ArrayList();
    private boolean i;

    public static abstract class e {
        protected final Matrix g = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    public m() {
        a(0.0f, 0.0f);
    }

    public void a(float f2, float f3) {
        a(f2, f3, 270.0f, 0.0f);
    }

    public void a(float f2, float f3, float f4, float f5) {
        b(f2);
        c(f3);
        d(f2);
        e(f3);
        f(f4);
        g((f4 + f5) % 360.0f);
        this.g.clear();
        this.h.clear();
        this.i = false;
    }

    public void b(float f2, float f3) {
        d dVar = new d();
        dVar.f8726a = f2;
        dVar.f8727b = f3;
        this.g.add(dVar);
        b bVar = new b(dVar, d(), e());
        a(bVar, bVar.a() + 270.0f, bVar.a() + 270.0f);
        d(f2);
        e(f3);
    }

    public void a(float f2, float f3, float f4, float f5, float f6, float f7) {
        c cVar = new c(f2, f3, f4, f5);
        cVar.e(f6);
        cVar.f(f7);
        this.g.add(cVar);
        a aVar = new a(cVar);
        float f8 = f6 + f7;
        boolean z = f7 < 0.0f;
        if (z) {
            f6 = (f6 + 180.0f) % 360.0f;
        }
        a(aVar, f6, z ? (180.0f + f8) % 360.0f : f8);
        double d2 = f8;
        d(((f2 + f4) * 0.5f) + (((f4 - f2) / 2.0f) * ((float) Math.cos(Math.toRadians(d2)))));
        e(((f3 + f5) * 0.5f) + (((f5 - f3) / 2.0f) * ((float) Math.sin(Math.toRadians(d2)))));
    }

    public void a(Matrix matrix, Path path) {
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            this.g.get(i).a(matrix, path);
        }
    }

    f a(final Matrix matrix) {
        a(g());
        final ArrayList arrayList = new ArrayList(this.h);
        return new f() { // from class: com.google.android.material.q.m.1
            @Override // com.google.android.material.q.m.f
            public void a(Matrix matrix2, com.google.android.material.p.a aVar, int i, Canvas canvas) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((f) it.next()).a(matrix, aVar, i, canvas);
                }
            }
        };
    }

    private void a(f fVar, float f2, float f3) {
        a(f2);
        this.h.add(fVar);
        f(f3);
    }

    boolean a() {
        return this.i;
    }

    private void a(float f2) {
        if (f() == f2) {
            return;
        }
        float f3 = ((f2 - f()) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        c cVar = new c(d(), e(), d(), e());
        cVar.e(f());
        cVar.f(f3);
        this.h.add(new a(cVar));
        f(f2);
    }

    float b() {
        return this.f8711a;
    }

    float c() {
        return this.f8712b;
    }

    float d() {
        return this.f8713c;
    }

    float e() {
        return this.f8714d;
    }

    private float f() {
        return this.e;
    }

    private float g() {
        return this.f;
    }

    private void b(float f2) {
        this.f8711a = f2;
    }

    private void c(float f2) {
        this.f8712b = f2;
    }

    private void d(float f2) {
        this.f8713c = f2;
    }

    private void e(float f2) {
        this.f8714d = f2;
    }

    private void f(float f2) {
        this.e = f2;
    }

    private void g(float f2) {
        this.f = f2;
    }

    static abstract class f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final Matrix f8728d = new Matrix();

        public abstract void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas);

        f() {
        }

        public final void a(com.google.android.material.p.a aVar, int i, Canvas canvas) {
            a(f8728d, aVar, i, canvas);
        }
    }

    static class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f8719a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f8720b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f8721c;

        public b(d dVar, float f, float f2) {
            this.f8719a = dVar;
            this.f8720b = f;
            this.f8721c = f2;
        }

        @Override // com.google.android.material.q.m.f
        public void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f8719a.f8727b - this.f8721c, this.f8719a.f8726a - this.f8720b), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f8720b, this.f8721c);
            matrix2.preRotate(a());
            aVar.a(canvas, matrix2, rectF, i);
        }

        float a() {
            return (float) Math.toDegrees(Math.atan((this.f8719a.f8727b - this.f8721c) / (this.f8719a.f8726a - this.f8720b)));
        }
    }

    static class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f8718a;

        public a(c cVar) {
            this.f8718a = cVar;
        }

        @Override // com.google.android.material.q.m.f
        public void a(Matrix matrix, com.google.android.material.p.a aVar, int i, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f8718a.a(), this.f8718a.b(), this.f8718a.c(), this.f8718a.d()), i, this.f8718a.e(), this.f8718a.f());
        }
    }

    public static class d extends e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f8726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f8727b;

        @Override // com.google.android.material.q.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f8726a, this.f8727b);
            path.transform(matrix);
        }
    }

    public static class c extends e {
        private static final RectF h = new RectF();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Deprecated
        public float f8722a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public float f8723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Deprecated
        public float f8724c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Deprecated
        public float f8725d;

        @Deprecated
        public float e;

        @Deprecated
        public float f;

        public c(float f, float f2, float f3, float f4) {
            a(f);
            b(f2);
            c(f3);
            d(f4);
        }

        @Override // com.google.android.material.q.m.e
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.g;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = h;
            rectF.set(a(), b(), c(), d());
            path.arcTo(rectF, e(), f(), false);
            path.transform(matrix);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float a() {
            return this.f8722a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float b() {
            return this.f8723b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float c() {
            return this.f8724c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float d() {
            return this.f8725d;
        }

        private void a(float f) {
            this.f8722a = f;
        }

        private void b(float f) {
            this.f8723b = f;
        }

        private void c(float f) {
            this.f8724c = f;
        }

        private void d(float f) {
            this.f8725d = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float e() {
            return this.e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float f() {
            return this.f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void e(float f) {
            this.e = f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f(float f) {
            this.f = f;
        }
    }
}
