package com.google.android.material.p;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final int[] g = new int[3];
    private static final float[] h = {0.0f, 0.5f, 1.0f};
    private static final int[] i = new int[4];
    private static final float[] j = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f8674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f8675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f8676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8677d;
    private int e;
    private int f;
    private final Path k;
    private Paint l;

    public a() {
        this(-16777216);
    }

    public a(int i2) {
        this.k = new Path();
        this.l = new Paint();
        this.f8674a = new Paint();
        a(i2);
        this.l.setColor(0);
        Paint paint = new Paint(4);
        this.f8675b = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f8676c = new Paint(paint);
    }

    public void a(int i2) {
        this.f8677d = androidx.core.graphics.a.b(i2, 68);
        this.e = androidx.core.graphics.a.b(i2, 20);
        this.f = androidx.core.graphics.a.b(i2, 0);
        this.f8674a.setColor(this.f8677d);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i2) {
        rectF.bottom += i2;
        rectF.offset(0.0f, -i2);
        int[] iArr = g;
        iArr[0] = this.f;
        iArr[1] = this.e;
        iArr[2] = this.f8677d;
        this.f8676c.setShader(new LinearGradient(rectF.left, rectF.top, rectF.left, rectF.bottom, iArr, h, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f8676c);
        canvas.restore();
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i2, float f, float f2) {
        boolean z = f2 < 0.0f;
        Path path = this.k;
        if (z) {
            int[] iArr = i;
            iArr[0] = 0;
            iArr[1] = this.f;
            iArr[2] = this.e;
            iArr[3] = this.f8677d;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            path.arcTo(rectF, f, f2);
            path.close();
            float f3 = -i2;
            rectF.inset(f3, f3);
            int[] iArr2 = i;
            iArr2[0] = 0;
            iArr2[1] = this.f8677d;
            iArr2[2] = this.e;
            iArr2[3] = this.f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f4 = 1.0f - (i2 / fWidth);
        float[] fArr = j;
        fArr[1] = f4;
        fArr[2] = ((1.0f - f4) / 2.0f) + f4;
        this.f8675b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, i, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        if (!z) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.l);
        }
        canvas.drawArc(rectF, f, f2, true, this.f8675b);
        canvas.restore();
    }

    public Paint a() {
        return this.f8674a;
    }
}
