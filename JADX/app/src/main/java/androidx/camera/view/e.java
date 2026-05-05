package androidx.camera.view;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import android.util.SizeF;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import androidx.camera.a.ai;
import androidx.camera.a.au;
import androidx.camera.view.PreviewView;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final PreviewView.c f1653a = PreviewView.c.FILL_CENTER;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Size f1654b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f1655c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1656d;
    private int e;
    private boolean f;
    private PreviewView.c g = f1653a;

    e() {
    }

    void a(au.c cVar, Size size, boolean z) {
        ai.a("PreviewTransform", "Transformation info set: " + cVar + " " + size + " " + z);
        this.f1655c = cVar.a();
        this.f1656d = cVar.b();
        this.e = cVar.c();
        this.f1654b = size;
        this.f = z;
    }

    Matrix a() {
        androidx.core.f.f.b(d());
        Matrix matrix = new Matrix();
        float[] fArrA = l.a(this.f1654b);
        matrix.setPolyToPoly(fArrA, 0, l.a(fArrA, -l.a(this.e)), 0, 4);
        return matrix;
    }

    void a(Size size, int i, View view) {
        if (d()) {
            if (view instanceof TextureView) {
                ((TextureView) view).setTransform(a());
            } else {
                Display display = view.getDisplay();
                if (display != null && display.getRotation() != this.e) {
                    ai.d("PreviewTransform", "Non-display rotation not supported with SurfaceView / PERFORMANCE mode.");
                }
            }
            RectF rectFC = c(size, i);
            view.setPivotX(0.0f);
            view.setPivotY(0.0f);
            view.setScaleX(rectFC.width() / this.f1654b.getWidth());
            view.setScaleY(rectFC.height() / this.f1654b.getHeight());
            view.setTranslationX(rectFC.left - view.getLeft());
            view.setTranslationY(rectFC.top - view.getTop());
        }
    }

    void a(PreviewView.c cVar) {
        this.g = cVar;
    }

    PreviewView.c b() {
        return this.g;
    }

    private RectF c(Size size, int i) {
        androidx.core.f.f.b(d());
        Matrix matrixD = d(size, i);
        float[] fArrA = l.a(this.f1654b);
        matrixD.mapPoints(fArrA);
        return l.a(fArrA);
    }

    private Matrix d(Size size, int i) {
        float[] fArrA;
        androidx.core.f.f.b(d());
        Matrix matrix = new Matrix();
        if (a(size)) {
            fArrA = l.a(size);
        } else {
            fArrA = l.a(a(size, i));
        }
        matrix.setPolyToPoly(l.a(new RectF(this.f1655c)), 0, l.a(fArrA, this.f1656d), 0, 4);
        if (this.f) {
            if (l.b(this.f1656d)) {
                matrix.preScale(1.0f, -1.0f, this.f1655c.centerX(), this.f1655c.centerY());
            } else {
                matrix.preScale(-1.0f, 1.0f, this.f1655c.centerX(), this.f1655c.centerY());
            }
        }
        return matrix;
    }

    RectF a(Size size, int i) {
        RectF rectF = new RectF(0.0f, 0.0f, size.getWidth(), size.getHeight());
        SizeF sizeFC = c();
        RectF rectF2 = new RectF(0.0f, 0.0f, sizeFC.getWidth(), sizeFC.getHeight());
        Matrix matrix = new Matrix();
        a(matrix, rectF2, rectF, this.g);
        matrix.mapRect(rectF2);
        return i == 1 ? a(rectF2, size.getWidth() / 2.0f) : rectF2;
    }

    /* JADX INFO: renamed from: androidx.camera.view.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1657a;

        static {
            int[] iArr = new int[PreviewView.c.values().length];
            f1657a = iArr;
            try {
                iArr[PreviewView.c.FIT_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1657a[PreviewView.c.FILL_CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f1657a[PreviewView.c.FIT_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f1657a[PreviewView.c.FILL_END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f1657a[PreviewView.c.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f1657a[PreviewView.c.FILL_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private static void a(Matrix matrix, RectF rectF, RectF rectF2, PreviewView.c cVar) {
        Matrix.ScaleToFit scaleToFit;
        switch (AnonymousClass1.f1657a[cVar.ordinal()]) {
            case 1:
            case 2:
                scaleToFit = Matrix.ScaleToFit.CENTER;
                break;
            case 3:
            case 4:
                scaleToFit = Matrix.ScaleToFit.END;
                break;
            case 5:
            case 6:
                scaleToFit = Matrix.ScaleToFit.START;
                break;
            default:
                ai.d("PreviewTransform", "Unexpected crop rect: " + cVar);
                scaleToFit = Matrix.ScaleToFit.FILL;
                break;
        }
        if (cVar == PreviewView.c.FIT_CENTER || cVar == PreviewView.c.FIT_START || cVar == PreviewView.c.FIT_END) {
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
        } else {
            matrix.setRectToRect(rectF2, rectF, scaleToFit);
            matrix.invert(matrix);
        }
    }

    private static RectF a(RectF rectF, float f) {
        float f2 = f + f;
        return new RectF(f2 - rectF.right, rectF.top, f2 - rectF.left, rectF.bottom);
    }

    private SizeF c() {
        androidx.core.f.f.a(this.f1655c);
        if (l.b(this.f1656d)) {
            return new SizeF(this.f1655c.height(), this.f1655c.width());
        }
        return new SizeF(this.f1655c.width(), this.f1655c.height());
    }

    boolean a(Size size) {
        float width = size.getWidth() / size.getHeight();
        SizeF sizeFC = c();
        return width >= (sizeFC.getWidth() - 0.5f) / (sizeFC.getHeight() + 0.5f) && width <= (sizeFC.getWidth() + 0.5f) / (sizeFC.getHeight() - 0.5f);
    }

    Bitmap a(Bitmap bitmap, Size size, int i) {
        if (!d()) {
            return bitmap;
        }
        Matrix matrixA = a();
        RectF rectFC = c(size, i);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postConcat(matrixA);
        matrix.postScale(rectFC.width() / this.f1654b.getWidth(), rectFC.height() / this.f1654b.getHeight());
        matrix.postTranslate(rectFC.left, rectFC.top);
        canvas.drawBitmap(bitmap, matrix, new Paint(7));
        return bitmapCreateBitmap;
    }

    Matrix b(Size size, int i) {
        if (!d()) {
            return null;
        }
        Matrix matrix = new Matrix();
        d(size, i).invert(matrix);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(0.0f, 0.0f, this.f1654b.getWidth(), this.f1654b.getHeight()), new RectF(0.0f, 0.0f, 1.0f, 1.0f), Matrix.ScaleToFit.FILL);
        matrix.postConcat(matrix2);
        return matrix;
    }

    private boolean d() {
        return (this.f1655c == null || this.f1654b == null) ? false : true;
    }
}
